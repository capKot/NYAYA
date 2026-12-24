package com.example.data

object LandmarkCasesData {
    val judgments: List<LandmarkJudgment> = listOf(
        LandmarkJudgment(
            id = "case_kesavananda",
            caseName = "Kesavananda Bharati v. State of Kerala",
            citation = "(1973) 4 SCC 225",
            year = "1973",
            court = "Supreme Court of India",
            bench = "13-Judge Constitutional Bench (7:6 majority)",
            status = LawStatus.ENACTED,
            tag = "Basic Structure",
            background = "Following Golaknath (1967), Parliament passed the 24th, 25th, and 29th Constitutional Amendments asserting unlimited power to amend any part of the Constitution, including Fundamental Rights.",
            facts = "Swami Kesavananda Bharati, head of the Edneer Mutt in Kerala, challenged Kerala's land reform statutes placed in the Ninth Schedule and the constitutionality of those amendments.",
            legalQuestions = listOf(
                "How wide is Parliament's amending power under Article 368?",
                "Can Parliament destroy Fundamental Rights or the identity of the Constitution through amendments?"
            ),
            arguments = listOf(
                "Petitioners: Amending power has implied limitations; Parliament cannot abrogate core human rights or the Constitution's essential features.",
                "Union of India: Constituent power under Article 368 is plenary and unlimited, enabling Parliament to rewrite any provision."
            ),
            finalJudgment = "Overruling Golaknath, the 13-judge bench held by a 7:6 majority that Parliament may amend any provision of the Constitution—including Fundamental Rights—provided the amendment does not alter or destroy its 'Basic Structure'.",
            principlesEstablished = listOf(
                "Doctrine of Basic Structure.",
                "Supremacy of the Constitution, judicial review, federalism, secularism, and separation of powers are core structural pillars.",
                "The Preamble is an integral part of the Constitution."
            ),
            constitutionalProvisions = listOf("Art. 368", "Art. 13", "Art. 14", "Art. 19", "Preamble"),
            practicalSignificance = "Remains India's supreme constitutional safeguard against authoritarian amendments and was reaffirmed in Minerva Mills and the NJAC case."
        ),
        LandmarkJudgment(
            id = "case_maneka",
            caseName = "Maneka Gandhi v. Union of India",
            citation = "(1978) 1 SCC 248",
            year = "1978",
            court = "Supreme Court of India",
            bench = "7-Judge Constitutional Bench",
            status = LawStatus.ENACTED,
            tag = "Golden Triangle",
            background = "A.K. Gopalan (1950) had interpreted Article 21 narrowly, holding that any enacted law's procedure sufficed even if unfair.",
            facts = "Maneka Gandhi's passport was impounded in 'public interest' under the Passports Act, 1967 without giving reasons or a pre-decisional hearing.",
            legalQuestions = listOf(
                "Does 'procedure established by law' under Article 21 require fairness and reasonableness?",
                "Are Articles 14, 19, and 21 independent silos or interconnected?"
            ),
            arguments = listOf(
                "Petitioner: Impounding without hearing violates natural justice and restricts liberty and free speech abroad.",
                "State: Passport impounding followed statutory procedure under Sec. 10(3)(c) of the Passports Act."
            ),
            finalJudgment = "The Court revolutionized Article 21, holding that any law depriving life or liberty must pass the tests of Articles 14, 19, and 21 together ('Golden Triangle'). Procedure must be 'fair, just and reasonable'.",
            principlesEstablished = listOf(
                "Interrelationship ('Golden Triangle') of Articles 14, 19, and 21.",
                "Substantive due process standard embedded into Indian constitutional law.",
                "Audi alteram partem (right to be heard) as part of fair administrative procedure."
            ),
            constitutionalProvisions = listOf("Art. 14", "Art. 19(1)(a)", "Art. 21"),
            practicalSignificance = "Opened the floodgates for expansive human-rights rulings covering privacy, legal aid, environment, health, and dignity."
        ),
        LandmarkJudgment(
            id = "case_vishaka",
            caseName = "Vishaka v. State of Rajasthan",
            citation = "(1997) 6 SCC 241",
            year = "1997",
            court = "Supreme Court of India",
            bench = "3-Judge Bench",
            status = LawStatus.ENACTED,
            tag = "Workplace Rights",
            background = "India lacked dedicated legislation addressing sexual harassment of women at the workplace despite ratifying CEDAW.",
            facts = "Following the brutal assault of social worker Bhanwari Devi in Rajasthan, women's rights NGOs filed a PIL under Article 32 seeking enforceable workplace protections.",
            legalQuestions = listOf(
                "Can the Supreme Court frame binding guidelines in a legislative vacuum to enforce Fundamental Rights?"
            ),
            arguments = listOf(
                "Petitioners: Sexual harassment violates gender equality, dignity, and the right to practice a profession safely.",
                "State: Recognized the seriousness and cooperated in designing preventive norms."
            ),
            finalJudgment = "The Court laid down the binding 'Vishaka Guidelines' under Articles 32 and 141, defining sexual harassment and mandating Internal Complaints Committees until Parliament enacted legislation.",
            principlesEstablished = listOf(
                "International conventions consistent with Fundamental Rights may be read into domestic law.",
                "Workplace safety from sexual harassment is part of Articles 14, 15, 19(1)(g), and 21."
            ),
            constitutionalProvisions = listOf("Art. 14", "Art. 15", "Art. 19(1)(g)", "Art. 21", "Art. 32", "Art. 141"),
            practicalSignificance = "Directly led to Parliament enacting the Sexual Harassment of Women at Workplace (Prevention, Prohibition and Redressal) Act, 2013 (POSH Act)."
        ),
        LandmarkJudgment(
            id = "case_puttaswamy",
            caseName = "K.S. Puttaswamy v. Union of India",
            citation = "(2017) 10 SCC 1",
            year = "2017",
            court = "Supreme Court of India",
            bench = "9-Judge Constitutional Bench (Unanimous)",
            status = LawStatus.ENACTED,
            tag = "Right to Privacy",
            background = "Earlier judgments (M.P. Sharma and Kharak Singh) had doubted whether privacy was a Fundamental Right under the Constitution.",
            facts = "Retired Justice K.S. Puttaswamy challenged the Aadhaar biometric scheme on the ground that mandatory collection of citizen biometrics violates privacy.",
            legalQuestions = listOf(
                "Is the Right to Privacy an intrinsic, protected Fundamental Right under Part III?"
            ),
            arguments = listOf(
                "Petitioners: Privacy underpins autonomy, dignity, and liberty in the digital era.",
                "Union: Privacy is a common-law or statutory right, not an enumerated Fundamental Right."
            ),
            finalJudgment = "In a unanimous 9-judge verdict, the Supreme Court held that privacy is a Fundamental Right intrinsically protected under Article 21 and Part III, expressly overruling M.P. Sharma and Kharak Singh.",
            principlesEstablished = listOf(
                "Four-fold proportionality test for restricting privacy: legality, legitimate State aim, proportionality, and procedural safeguards.",
                "Informational, bodily, and decisional autonomy recognized."
            ),
            constitutionalProvisions = listOf("Art. 14", "Art. 19", "Art. 21"),
            practicalSignificance = "Shaped data protection law (DPDP Act, 2023), surveillance challenges, and decriminalization rulings such as Navtej Singh Johar."
        ),
        LandmarkJudgment(
            id = "case_shreya_singhal",
            caseName = "Shreya Singhal v. Union of India",
            citation = "(2015) 5 SCC 1",
            year = "2015",
            court = "Supreme Court of India",
            bench = "2-Judge Bench",
            status = LawStatus.ENACTED,
            tag = "Free Speech Online",
            background = "Several citizens were arrested over social-media posts under Section 66A of the Information Technology Act, 2000.",
            facts = "Law student Shreya Singhal filed a PIL challenging the vague and overbroad language ('grossly offensive', 'menacing', 'annoyance') of Sec. 66A.",
            legalQuestions = listOf(
                "Does Sec. 66A violate freedom of speech under Article 19(1)(a) without falling within Article 19(2)?"
            ),
            arguments = listOf(
                "Petitioners: Vague criminal terms create a chilling effect on legitimate online expression.",
                "Union: Cyber speech moves rapidly and warrants broader regulatory powers."
            ),
            finalJudgment = "The Court struck down Section 66A in its entirety as unconstitutional and read down Section 79(3)(b) so intermediaries need take down content only upon a court order or reasoned government direction.",
            principlesEstablished = listOf(
                "Distinction between 'discussion', 'advocacy', and 'incitement'—only incitement can be punished.",
                "Vague criminal speech restrictions causing a chilling effect are void."
            ),
            constitutionalProvisions = listOf("Art. 19(1)(a)", "Art. 19(2)", "Art. 14"),
            practicalSignificance = "India's defining digital free-speech precedent protecting citizens and online intermediaries."
        ),
        LandmarkJudgment(
            id = "case_minerva_mills",
            caseName = "Minerva Mills v. Union of India",
            citation = "(1980) 3 SCC 625",
            year = "1980",
            court = "Supreme Court of India",
            bench = "5-Judge Constitutional Bench",
            status = LawStatus.ENACTED,
            tag = "Judicial Review",
            background = "The 42nd Amendment (1976) inserted Clauses (4) and (5) into Article 368 claiming zero judicial review over constitutional amendments and placing DPSPs above Articles 14 and 19.",
            facts = "Minerva Mills, a textile company taken over by the government, challenged the Sick Textile Undertakings Act and the validity of those 42nd Amendment clauses.",
            legalQuestions = listOf(
                "Can Parliament grant itself unlimited amending power immune from judicial scrutiny?",
                "Can Directive Principles completely override Fundamental Rights?"
            ),
            arguments = listOf(
                "Petitioners: Destroying judicial review destroys the Constitution's limited-government promise.",
                "Union: Social-welfare directives justify shielding amendments from judicial invalidation."
            ),
            finalJudgment = "Struck down Clauses (4) and (5) of Article 368 and Section 4 of the 42nd Amendment, holding that a limited amending power and harmony between Fundamental Rights and DPSPs are part of the Basic Structure.",
            principlesEstablished = listOf(
                "Parliament cannot enlarge its own limited amending power into an absolute one.",
                "Harmony and balance between Part III and Part IV is an essential feature."
            ),
            constitutionalProvisions = listOf("Art. 14", "Art. 19", "Art. 31C", "Art. 368"),
            practicalSignificance = "Cemented judicial review as an unamendable pillar of Indian democracy."
        ),
        LandmarkJudgment(
            id = "case_gopalan",
            caseName = "A.K. Gopalan v. State of Madras",
            citation = "AIR 1950 SC 27",
            year = "1950",
            court = "Supreme Court of India",
            bench = "6-Judge Bench",
            status = LawStatus.HISTORICAL,
            tag = "Overruled Precedent",
            background = "One of the earliest constitutional rulings testing preventive detention immediately after the Constitution came into force.",
            facts = "A.K. Gopalan challenged his detention under the Preventive Detention Act, 1950 as violating Articles 19, 21, and 22.",
            legalQuestions = listOf(
                "Did Article 21 require laws to satisfy substantive fairness?"
            ),
            arguments = listOf(
                "Petitioner: 'Law' must mean natural justice and due process.",
                "State: 'Procedure established by law' means any validly enacted statute."
            ),
            finalJudgment = "Adopted a narrow, positivist view separating Articles 19 and 21 into watertight compartments. Later explicitly overruled by R.C. Cooper (1970) and Maneka Gandhi (1978).",
            principlesEstablished = listOf(
                "Historical milestone illustrating the evolution from strict literalism to purposive rights jurisprudence."
            ),
            constitutionalProvisions = listOf("Art. 19", "Art. 21", "Art. 22"),
            practicalSignificance = "Essential for BA LLB exams to contrast with Maneka Gandhi (1978) and K.S. Puttaswamy (2017)."
        )
    )
}
