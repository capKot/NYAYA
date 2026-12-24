package com.example.data

object StudentZoneData {
    val subjects: List<SubjectNote> = listOf(
        SubjectNote(
            id = "sub_const_1",
            semester = "Semester 1",
            subject = "Constitutional Law I",
            code = "BALLB-101",
            progressPercent = 72,
            topics = listOf("Preamble & Salient Features", "Federalism & Union-State", "Fundamental Rights (Art. 12–35)", "DPSP & Fundamental Duties", "Basic Structure Doctrine"),
            summaryNotes = "Focus heavily on the transformation from A.K. Gopalan (1950) to Maneka Gandhi (1978), the Golden Triangle (Art. 14–19–21), reasonable restrictions under Art. 19(2)–(6), and the harmony between Fundamental Rights and DPSPs in Minerva Mills (1980). Always cite the exact Article clause and bench strength in exam answers.",
            examQuestions = listOf(
                "Critically examine the Doctrine of Basic Structure with reference to Kesavananda Bharati and Minerva Mills.",
                "Explain how Article 21 expanded into a repository of implied rights including Privacy and Dignity.",
                "Distinguish between 'Equality before Law' and 'Equal Protection of Laws' under Article 14."
            ),
            keyCaseBriefs = listOf("Kesavananda Bharati (1973)", "Maneka Gandhi (1978)", "K.S. Puttaswamy (2017)", "E.P. Royappa (1974)")
        ),
        SubjectNote(
            id = "sub_contract_1",
            semester = "Semester 1",
            subject = "Law of Contract I",
            code = "BALLB-102",
            progressPercent = 58,
            topics = listOf("Offer & Acceptance", "Consideration (Sec. 2(d))", "Capacity to Contract", "Free Consent (Sec. 14–19)", "Breach & Damages (Sec. 73–74)"),
            summaryNotes = "An enforceable contract requires proposal + acceptance = promise, lawful consideration, competent parties, free consent (no coercion, undue influence, fraud, misrepresentation, or mistake), and lawful object. Memorize Carlill v. Carbolic Smoke Ball (general offer) and Mohori Bibee v. Dharmodas Ghose (minor's agreement void ab initio).",
            examQuestions = listOf(
                "All contracts are agreements, but all agreements are not contracts. Explain with Sec. 10 ICA, 1872.",
                "Define Free Consent and distinguish between Coercion (Sec. 15) and Undue Influence (Sec. 16).",
                "What are the rules for assessment of damages under Sections 73 and 74?"
            ),
            keyCaseBriefs = listOf("Mohori Bibee v. Dharmodas Ghose (1903)", "Balfour v. Balfour (1919)", "Hadley v. Baxendale (1854)")
        ),
        SubjectNote(
            id = "sub_penal_1",
            semester = "Semester 1",
            subject = "Indian Penal Law (BNS)",
            code = "BALLB-103",
            progressPercent = 45,
            topics = listOf("Actus Reus & Mens Rea", "General Exceptions", "Abetment & Conspiracy", "Offences Against Body", "BNS vs IPC Key Reforms"),
            summaryNotes = "Master the transition from IPC 1860 to Bharatiya Nyaya Sanhita 2023 (effective 1 July 2024): Sec. 4 adds community service, Sec. 103 replaces IPC 302 (adding mob lynching clause), Sec. 111 introduces organised crime, and Sec. 318 consolidates cheating offences.",
            examQuestions = listOf(
                "Explain the elements of crime (Actus Reus and Mens Rea) and strict liability exceptions.",
                "Compare Section 103 of BNS 2023 with the erstwhile Section 302 of IPC 1860.",
                "Discuss the scope of right of private defence of body and property."
            ),
            keyCaseBriefs = listOf("R. v. Dudley & Stephens (1884)", "Bachan Singh v. State of Punjab (1980)", "K.M. Nanavati v. State of Maharashtra (1961)")
        ),
        SubjectNote(
            id = "sub_legal_history",
            semester = "Semester 1",
            subject = "Indian Legal History",
            code = "BALLB-104",
            progressPercent = 64,
            topics = listOf("Mayor's Courts & Regulating Act 1773", "Charter Act 1833 & Law Commissions", "High Courts Act 1861", "Government of India Act 1935", "Constituent Assembly Debates"),
            summaryNotes = "Trace how modern Indian courts evolved from the Presidency towns' Mayor's Courts (1726), Supreme Court at Fort William (1774), codification era (First Law Commission under Macaulay), High Courts amalgamation (1861), and federal structure in the Government of India Act, 1935 leading to the Constitution of 1950.",
            examQuestions = listOf(
                "Trace the constitutional significance of the Regulating Act, 1773 and Raja Nandakumar's trial.",
                "Discuss the contribution of the First Law Commission toward codifying Indian criminal law."
            ),
            keyCaseBriefs = listOf("Raja Nandakumar Trial (1775)", "Patna Case (1777)", "Cossijurah Case (1779)")
        ),
        SubjectNote(
            id = "sub_sociology",
            semester = "Semester 1",
            subject = "Sociology & Law",
            code = "BALLB-105",
            progressPercent = 50,
            topics = listOf("Law as Social Engineering", "Custom & Social Norms", "Caste, Class & Affirmative Action", "Gender Justice & Family", "Access to Justice"),
            summaryNotes = "Explores Roscoe Pound's theory of social engineering, Émile Durkheim's legal solidarity, and how Indian constitutional provisions (Art. 15, 17, 39A, 44) actively reform entrenched social inequities alongside grassroots Lok Adalats and legal aid.",
            examQuestions = listOf(
                "Explain Roscoe Pound's concept of 'Law as Social Engineering' in the Indian constitutional context.",
                "Analyze the interplay between personal customs and statutory reform in India."
            ),
            keyCaseBriefs = listOf("Indra Sawhney v. Union of India (1992)", "Vishaka v. State of Rajasthan (1997)")
        )
    )

    val dictionary: List<LegalDictionaryTerm> = listOf(
        LegalDictionaryTerm("Audi Alteram Partem", "Latin Maxim", "Hear the other side. No person should be condemned or suffer adverse civil action without a fair opportunity to be heard.", "Applied in Maneka Gandhi (1978) to passport impounding."),
        LegalDictionaryTerm("Ratio Decidendi", "Latin Maxim", "The core legal principle or rationale upon which a court's decision rests. Forms binding precedent under Article 141.", "Contrast with Obiter Dicta (passing remarks)."),
        LegalDictionaryTerm("Obiter Dicta", "Latin Maxim", "Judicial remarks made 'by the way' that are not essential to deciding the immediate dispute; persuasive rather than binding.", "Often provides guidance on future statutory interpretation."),
        LegalDictionaryTerm("Habeas Corpus", "Latin Writ", "'To have the body.' A writ compelling production of a detained person to verify legality of detention.", "Core remedy under Articles 32 and 226."),
        LegalDictionaryTerm("Res Judicata", "Latin Doctrine", "A matter already judged. Prevents relitigation of the same issue between the same parties once finally decided.", "Codified in Section 11, CPC, 1908."),
        LegalDictionaryTerm("Stare Decisis", "Latin Doctrine", "To stand by things decided. Requires lower courts to follow higher court precedents for predictability and fairness.", "Constitutionalized via Article 141."),
        LegalDictionaryTerm("Sub Judice", "Latin Term", "Under judicial consideration. A matter pending before a court that should not be improperly commented upon.", "Protects fair trial integrity."),
        LegalDictionaryTerm("Suo Motu", "Latin Term", "On its own motion. Action initiated directly by a court or commission without a formal petition filed by a party.", "Frequently invoked by Supreme Court & High Courts for urgent public issues."),
        LegalDictionaryTerm("Locus Standi", "Latin Term", "The right or capacity to bring an action in court. Relaxed in India for Public Interest Litigations (PILs).", "Allows public-spirited citizens to espouse rights of the vulnerable."),
        LegalDictionaryTerm("Mens Rea", "Latin Maxim", "Guilty mind or criminal intent required alongside actus reus (guilty act) for most criminal offences.", "Strict liability offences are statutory exceptions.")
    )

    val quizzes: List<LegalQuiz> = listOf(
        LegalQuiz(
            id = "quiz_const_fundamentals",
            title = "Constitution & Rights Sprint",
            subtitle = "5 MCQs · Part III, Art. 32 & Basic Structure",
            isMockExam = false,
            questions = listOf(
                QuizQuestion(
                    id = "q1",
                    prompt = "Which landmark judgment formally established the Doctrine of Basic Structure?",
                    options = listOf("Golaknath v. State of Punjab", "Kesavananda Bharati v. State of Kerala", "A.K. Gopalan v. State of Madras", "S.R. Bommai v. Union of India"),
                    correctIndex = 1,
                    explanation = "A 13-judge bench in Kesavananda Bharati (1973) held by a 7:6 majority that Parliament cannot alter the Constitution's Basic Structure.",
                    citation = "(1973) 4 SCC 225"
                ),
                QuizQuestion(
                    id = "q2",
                    prompt = "Dr. B.R. Ambedkar described which Article as the 'heart and soul' of the Constitution?",
                    options = listOf("Article 14", "Article 19", "Article 21", "Article 32"),
                    correctIndex = 3,
                    explanation = "Article 32 guarantees direct constitutional remedies before the Supreme Court to enforce Fundamental Rights.",
                    citation = "Art. 32, Constitution of India"
                ),
                QuizQuestion(
                    id = "q3",
                    prompt = "Which unanimous 9-judge judgment declared the Right to Privacy a Fundamental Right?",
                    options = listOf("Shreya Singhal v. Union of India", "K.S. Puttaswamy v. Union of India", "Maneka Gandhi v. Union of India", "Minerva Mills v. Union of India"),
                    correctIndex = 1,
                    explanation = "In 2017, the 9-judge bench unanimously overruled M.P. Sharma and Kharak Singh to hold privacy intrinsic to Article 21.",
                    citation = "(2017) 10 SCC 1"
                ),
                QuizQuestion(
                    id = "q4",
                    prompt = "Which Amendment converted the Right to Property into a constitutional right under Article 300A?",
                    options = listOf("42nd Amendment (1976)", "44th Amendment (1978)", "86th Amendment (2002)", "101st Amendment (2016)"),
                    correctIndex = 1,
                    explanation = "The 44th Constitutional Amendment Act, 1978 removed Article 19(1)(f) and Art. 31, inserting Article 300A.",
                    citation = "44th Amendment Act, 1978"
                ),
                QuizQuestion(
                    id = "q5",
                    prompt = "Which Articles together constitute the 'Golden Triangle' articulated in Maneka Gandhi?",
                    options = listOf("Articles 12, 13 & 14", "Articles 14, 19 & 21", "Articles 20, 21 & 22", "Articles 32, 136 & 226"),
                    correctIndex = 1,
                    explanation = "Any law curtailing personal liberty must satisfy equality (Art. 14), freedoms (Art. 19), and fair procedure (Art. 21) simultaneously.",
                    citation = "(1978) 1 SCC 248"
                )
            )
        ),
        LegalQuiz(
            id = "mock_bns_contract",
            title = "BA LLB Sem-1 Mock Exam",
            subtitle = "6 MCQs · BNS 2023, BNSS, BSA & Contracts",
            isMockExam = true,
            questions = listOf(
                QuizQuestion(
                    id = "m1",
                    prompt = "Which Act replaced the Indian Penal Code, 1860 effective 1 July 2024?",
                    options = listOf("Bharatiya Sakshya Adhiniyam", "Bharatiya Nyaya Sanhita, 2023", "Bharatiya Nagarik Suraksha Sanhita", "Code of Civil Procedure"),
                    correctIndex = 1,
                    explanation = "BNS 2023 replaced IPC 1860; BNSS replaced CrPC 1973; BSA replaced IEA 1872.",
                    citation = "Act 45 of 2023"
                ),
                QuizQuestion(
                    id = "m2",
                    prompt = "Under BNS 2023, which section prescribes punishment for murder (replacing IPC Sec. 302)?",
                    options = listOf("Section 4", "Section 103", "Section 111", "Section 318"),
                    correctIndex = 1,
                    explanation = "Section 103 BNS prescribes punishment for murder, including mob lynching in clause (2).",
                    citation = "Sec. 103, BNS 2023"
                ),
                QuizQuestion(
                    id = "m3",
                    prompt = "Which section of the Bharatiya Sakshya Adhiniyam, 2023 replaces IEA Section 65B for electronic record certificates?",
                    options = listOf("Section 45", "Section 61", "Section 63", "Section 173"),
                    correctIndex = 2,
                    explanation = "Section 63 BSA governs admissibility and hash-value certification of secondary electronic records.",
                    citation = "Sec. 63, BSA 2023"
                ),
                QuizQuestion(
                    id = "m4",
                    prompt = "Under the Indian Contract Act, 1872, an agreement entered into by a minor is:",
                    options = listOf("Valid", "Voidable at minor's option", "Void ab initio", "Unlawful"),
                    correctIndex = 2,
                    explanation = "In Mohori Bibee v. Dharmodas Ghose (1903), the Privy Council held a minor's agreement is void ab initio.",
                    citation = "Sec. 10–11, ICA 1872"
                ),
                QuizQuestion(
                    id = "m5",
                    prompt = "What does the Latin maxim 'Audi Alteram Partem' mean?",
                    options = listOf("Let the buyer beware", "Hear the other side", "Things speak for themselves", "Without day"),
                    correctIndex = 1,
                    explanation = "A fundamental rule of natural justice requiring fair hearing before adverse action.",
                    citation = "Natural Justice"
                ),
                QuizQuestion(
                    id = "m6",
                    prompt = "In which landmark case was Section 66A of the IT Act, 2000 struck down?",
                    options = listOf("Anuradha Bhasin v. UOI", "Shreya Singhal v. UOI", "Vishaka v. State of Rajasthan", "Navtej Singh Johar v. UOI"),
                    correctIndex = 1,
                    explanation = "Section 66A was struck down in 2015 for vagueness and chilling legitimate online speech under Art. 19(1)(a).",
                    citation = "(2015) 5 SCC 1"
                )
            )
        )
    )
}
