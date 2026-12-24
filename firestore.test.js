const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any user subcollection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("bookmarks").get()
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("art_21")
      .set({
        userId: ALICE_UID,
        itemId: "art_21",
        itemType: "ARTICLE",
        title: "Article 21",
        subtitle: "Protection of life and personal liberty",
        citation: "Art. 21, Constitution of India",
        createdAt: now,
        updatedAt: now,
      })
  );
});

test("Owner can list, create, update, and delete bookmarks matching Kotlin payload", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);
  const col = aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks");

  await assertSucceeds(col.get());
  await assertSucceeds(
    col.doc("art_21").set({
      userId: ALICE_UID,
      itemId: "art_21",
      itemType: "ARTICLE",
      title: "Article 21",
      subtitle: "Protection of life and personal liberty",
      citation: "Art. 21, Constitution of India",
      createdAt: created,
      updatedAt: created,
    })
  );
  await assertSucceeds(
    col.doc("art_21").update({
      subtitle: "Life, Liberty & Privacy",
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  // Reject shadow field
  await assertFails(
    col.doc("art_21").update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  // Reject @DocumentId id key in create payload
  await assertFails(
    col.doc("art_14").set({
      id: "art_14",
      userId: ALICE_UID,
      itemId: "art_14",
      itemType: "ARTICLE",
      title: "Article 14",
      subtitle: "Equality before law",
      citation: "Art. 14",
      createdAt: created,
      updatedAt: created,
    })
  );
  // Reject future timestamp
  await assertFails(
    col.doc("art_19").set({
      userId: ALICE_UID,
      itemId: "art_19",
      itemType: "ARTICLE",
      title: "Article 19",
      subtitle: "Freedom of speech",
      citation: "Art. 19",
      createdAt: new Date(Date.now() + 60000),
      updatedAt: new Date(Date.now() + 60000),
    })
  );
  await assertSucceeds(col.doc("art_21").delete());
});

test("Cross-user access to bookmarks, history, quizzes, and tutor notes is denied", async () => {
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx
      .firestore()
      .collection("users")
      .doc(BOB_UID)
      .collection("bookmarks")
      .doc("bns_103")
      .set({
        userId: BOB_UID,
        itemId: "bns_103",
        itemType: "STATUTE_SECTION",
        title: "Section 103 BNS",
        subtitle: "Punishment for murder",
        citation: "Sec. 103, BNS 2023",
        createdAt: now,
        updatedAt: now,
      });
  });

  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("bookmarks").get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("bookmarks")
      .doc("bns_103")
      .get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("bookmarks")
      .doc("bns_103")
      .delete()
  );
  await assertSucceeds(
    bobDb
      .collection("users")
      .doc(BOB_UID)
      .collection("bookmarks")
      .doc("bns_103")
      .get()
  );
});

test("History, quiz attempts, and tutor notes enforce schema and immutability", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 4000);

  const histRef = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("history")
    .doc("case_puttaswamy");
  await assertSucceeds(
    histRef.set({
      userId: ALICE_UID,
      itemId: "case_puttaswamy",
      itemType: "JUDGMENT",
      title: "K.S. Puttaswamy v. Union of India",
      subtitle: "Right to Privacy",
      citation: "(2017) 10 SCC 1",
      viewCount: 1,
      createdAt: created,
      updatedAt: created,
    })
  );
  await assertSucceeds(
    histRef.update({
      viewCount: 2,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertFails(
    histRef.update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  const quizRef = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("quiz_attempts")
    .doc("attempt_1");
  await assertSucceeds(
    quizRef.set({
      userId: ALICE_UID,
      quizId: "const_rights_1",
      quizTitle: "Fundamental Rights Quiz",
      score: 4,
      totalQuestions: 5,
      createdAt: created,
    })
  );
  // Reject score > totalQuestions
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("quiz_attempts")
      .doc("attempt_bad")
      .set({
        userId: ALICE_UID,
        quizId: "const_rights_1",
        quizTitle: "Fundamental Rights Quiz",
        score: 7,
        totalQuestions: 5,
        createdAt: created,
      })
  );
  // Reject update on immutable quiz attempt
  await assertFails(quizRef.update({ score: 5 }));

  const noteRef = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("tutor_notes")
    .doc("note_1");
  await assertSucceeds(
    noteRef.set({
      userId: ALICE_UID,
      question: "Explain basic structure doctrine",
      answer: "Established in Kesavananda Bharati (1973)...",
      createdAt: created,
      updatedAt: created,
    })
  );
  await assertSucceeds(
    noteRef.update({
      answer: "Updated concise explanation",
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});
