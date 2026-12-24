package com.example.data

object ConstitutionData {
    const val LAST_VERIFIED = "24 Dec 2026"
    const val SOURCE = "Legislative Department, Ministry of Law & Justice (India Code)"

    val preambleText = """
        WE, THE PEOPLE OF INDIA, having solemnly resolved to constitute India into a SOVEREIGN SOCIALIST SECULAR DEMOCRATIC REPUBLIC and to secure to all its citizens:

        JUSTICE, social, economic and political;
        LIBERTY of thought, expression, belief, faith and worship;
        EQUALITY of status and of opportunity;
        and to promote among them all
        FRATERNITY assuring the dignity of the individual and the unity and integrity of the Nation;

        IN OUR CONSTITUENT ASSEMBLY this twenty-sixth day of November, 1949, do HEREBY ADOPT, ENACT AND GIVE TO OURSELVES THIS CONSTITUTION.
    """.trimIndent()

    val preambleNotes = "The words 'Socialist', 'Secular', and 'Integrity' were added by the 42nd Constitutional Amendment Act, 1976. In Kesavananda Bharati v. State of Kerala (1973), the Supreme Court held that the Preamble is an integral part of the Constitution and reflects its Basic Structure."

    val parts: List<ConstitutionPart> = listOf(
        ConstitutionPart("Part I", "The Union and its Territory", "Art. 1–4", "Name, territory, admission, and formation of States."),
        ConstitutionPart("Part II", "Citizenship", "Art. 5–11", "Citizenship at commencement and Parliament's power to regulate it."),
        ConstitutionPart("Part III", "Fundamental Rights", "Art. 12–35", "Justiciable rights guaranteeing equality, freedoms, life, religion, and remedies."),
        ConstitutionPart("Part IV", "Directive Principles (DPSP)", "Art. 36–51", "Non-justiciable governance guidelines for a welfare state."),
        ConstitutionPart("Part IVA", "Fundamental Duties", "Art. 51A", "Eleven civic duties added by the 42nd and 86th Amendments."),
        ConstitutionPart("Part V", "The Union", "Art. 52–151", "President, PM, Council of Ministers, Parliament, Supreme Court, CAG."),
        ConstitutionPart("Part VI", "The States", "Art. 152–237", "Governor, Chief Minister, State Legislatures, High Courts, Subordinate Courts."),
        ConstitutionPart("Part VIII", "The Union Territories", "Art. 239–242", "Administration of UTs including Delhi and Puducherry."),
        ConstitutionPart("Part IX", "The Panchayats", "Art. 243–243O", "Three-tier rural local self-government (73rd Amendment)."),
        ConstitutionPart("Part IXA", "The Municipalities", "Art. 243P–243ZG", "Urban local bodies (74th Amendment)."),
        ConstitutionPart("Part IXB", "Co-operative Societies", "Art. 243ZH–243ZT", "Democratic governance of co-operative institutions."),
        ConstitutionPart("Part X", "Scheduled & Tribal Areas", "Art. 244–244A", "Special administration of Fifth and Sixth Schedule areas."),
        ConstitutionPart("Part XI", "Union–State Relations", "Art. 245–263", "Legislative and administrative distribution of powers."),
        ConstitutionPart("Part XII", "Finance, Property & Suits", "Art. 264–300A", "Taxation, GST Council, Finance Commission, Right to Property."),
        ConstitutionPart("Part XIII", "Trade & Commerce", "Art. 301–307", "Freedom of inter-State trade and commerce."),
        ConstitutionPart("Part XIV", "Services & Tribunals", "Art. 308–323B", "Civil services, UPSC/SPSC, and administrative tribunals."),
        ConstitutionPart("Part XV", "Elections", "Art. 324–329A", "Election Commission of India and adult suffrage."),
        ConstitutionPart("Part XVII", "Official Language", "Art. 343–351", "Languages of the Union, States, and higher judiciary."),
        ConstitutionPart("Part XVIII", "Emergency Provisions", "Art. 352–360", "National, State (President's Rule), and Financial Emergencies."),
        ConstitutionPart("Part XX", "Amendment Procedure", "Art. 368", "Parliament's constituent power to amend the Constitution."),
        ConstitutionPart("Part XXI", "Temporary & Special Provisions", "Art. 369–392", "Special provisions for select States and transitional matters.")
    )

    val amendments: List<ConstitutionalAmendment> = listOf(
        ConstitutionalAmendment("1st Amendment", "1951", "Reasonable Restrictions & Ninth Schedule", "Added reasonable restrictions to Art. 19(1)(a), empowered State for socially/educationally backward classes (Art. 15(4)), and introduced the Ninth Schedule.", "Art. 15, 19, 31A, 31B"),
        ConstitutionalAmendment("42nd Amendment", "1976", "Comprehensive Constitutional Overhaul", "Inserted 'Socialist', 'Secular', 'Integrity' in Preamble, added Fundamental Duties (Part IVA) and Art. 39A (Free Legal Aid). Clauses curtailing judicial review were later struck down in Minerva Mills.", "Preamble, Art. 39A, 51A, 368"),
        ConstitutionalAmendment("44th Amendment", "1978", "Safeguards on Emergency & Right to Property", "Converted Right to Property into a constitutional legal right (Art. 300A), replaced 'internal disturbance' with 'armed rebellion' in Art. 352, and protected Art. 20 & 21 during Emergency.", "Art. 19, 20, 21, 300A, 352"),
        ConstitutionalAmendment("73rd Amendment", "1992", "Constitutional Status for Panchayati Raj", "Added Part IX and Eleventh Schedule mandating three-tier local self-government with reservations for women and SCs/STs.", "Art. 243–243O"),
        ConstitutionalAmendment("86th Amendment", "2002", "Right to Elementary Education", "Inserted Art. 21A guaranteeing free and compulsory education for children aged 6–14 years and added Art. 51A(k).", "Art. 21A, 45, 51A(k)"),
        ConstitutionalAmendment("101st Amendment", "2016", "Goods and Services Tax (GST)", "Introduced unified indirect tax framework, Art. 246A concurrent GST powers, and the GST Council (Art. 279A).", "Art. 246A, 269A, 279A"),
        ConstitutionalAmendment("103rd Amendment", "2019", "EWS Reservation", "Permitted up to 10% reservation for Economically Weaker Sections in education and public employment; upheld in Janhit Abhiyan (2022).", "Art. 15(6), 16(6)"),
        ConstitutionalAmendment("106th Amendment", "2023", "Nari Shakti Vandan Adhiniyam", "Provided one-third reservation of seats for women in the Lok Sabha, State Legislative Assemblies, and NCT of Delhi Assembly (effective post-delimitation).", "Art. 239AA, 330A, 332A, 334A")
    )

    val articles: List<ConstitutionArticle> = listOf(
        ConstitutionArticle(
            id = "art_1",
            number = "1",
            title = "Name and territory of the Union",
            part = "Part I",
            category = "Union & Territory",
            originalText = "(1) India, that is Bharat, shall be a Union of States. (2) The States and the territories thereof shall be as specified in the First Schedule. (3) The territory of India comprises territories of States, Union territories, and territories acquired.",
            simpleExplanation = "Describes India as an indestructible 'Union of States' rather than a loose federation formed by an agreement among States. No State has a unilateral right to secede.",
            practicalExamples = listOf(
                "Parliament can reorganize State boundaries (as with Telangana in 2014) under Articles 2 and 3 without needing unanimity from States.",
                "India holds sovereignty over both States and Union Territories listed in the First Schedule."
            ),
            relatedArticles = listOf("Art. 2", "Art. 3", "Art. 4"),
            landmarkJudgments = listOf("In re Berubari Union (1960)", "State of West Bengal v. Union of India (1963)")
        ),
        ConstitutionArticle(
            id = "art_12",
            number = "12",
            title = "Definition of 'State'",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "In this Part, unless the context otherwise requires, 'the State' includes the Government and Parliament of India and the Government and the Legislature of each of the States and all local or other authorities within the territory of India or under the control of the Government of India.",
            simpleExplanation = "Fundamental Rights are generally enforceable against 'the State'. Article 12 defines how broadly 'State' applies—including ministries, municipalities, public sector corporations, and government-controlled universities.",
            practicalExamples = listOf(
                "A municipal corporation denying a street license arbitrarily can be challenged under Part III.",
                "Statutory bodies like LIC, ONGC, and public universities fall within 'other authorities' when under pervasive government control."
            ),
            relatedArticles = listOf("Art. 13", "Art. 32", "Art. 226"),
            landmarkJudgments = listOf("R.D. Shetty v. IAAI (1979)", "Ajay Hasia v. Khalid Mujib (1981)", "Pradeep Kumar Biswas v. Indian Institute of Chemical Biology (2002)")
        ),
        ConstitutionArticle(
            id = "art_13",
            number = "13",
            title = "Laws inconsistent with Fundamental Rights",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "(1) Pre-constitutional laws inconsistent with Part III are void to the extent of such inconsistency. (2) The State shall not make any law which takes away or abridges the rights conferred by this Part and any law made in contravention of this clause shall, to the extent of the contravention, be void.",
            simpleExplanation = "This is the bedrock of Judicial Review in India. Courts can strike down statutes, ordinances, rules, or notifications that violate Fundamental Rights.",
            practicalExamples = listOf(
                "Section 66A of the IT Act was struck down as unconstitutional in Shreya Singhal because it violated Article 19(1)(a).",
                "Doctrines of Eclipse and Severability allow courts to strike only the offending portion of a statute."
            ),
            relatedArticles = listOf("Art. 12", "Art. 32", "Art. 226", "Art. 368"),
            landmarkJudgments = listOf("Kesavananda Bharati v. State of Kerala (1973)", "Minerva Mills v. Union of India (1980)", "Shreya Singhal v. Union of India (2015)"),
            isPopular = true
        ),
        ConstitutionArticle(
            id = "art_14",
            number = "14",
            title = "Equality before law",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "The State shall not deny to any person equality before the law or the equal protection of the laws within the territory of India.",
            simpleExplanation = "Guarantees two pillars: (1) no person is above the law, and (2) equals must be treated equally. It forbids arbitrary State action while permitting reasonable classification based on intelligible differentia.",
            practicalExamples = listOf(
                "Progressive income-tax slabs are valid because higher earners form a reasonable class with a rational nexus to fiscal equity.",
                "Arbitrary cancellation of a competitive exam merit list without fair basis violates Article 14."
            ),
            relatedArticles = listOf("Art. 15", "Art. 16", "Art. 21"),
            landmarkJudgments = listOf("E.P. Royappa v. State of Tamil Nadu (1974)", "Maneka Gandhi v. Union of India (1978)", "Navtej Singh Johar v. Union of India (2018)"),
            isPopular = true
        ),
        ConstitutionArticle(
            id = "art_15",
            number = "15",
            title = "Prohibition of discrimination",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "The State shall not discriminate against any citizen on grounds only of religion, race, caste, sex, place of birth or any of them; while permitting special provisions for women, children, socially and educationally backward classes, SCs, STs, and economically weaker sections.",
            simpleExplanation = "Prohibits unfair discrimination against citizens on protected grounds while constitutionally recognizing affirmative action to lift historically disadvantaged communities.",
            practicalExamples = listOf(
                "A public restaurant or park cannot bar entry based on caste or religion.",
                "Special scholarships and seats for women or disadvantaged groups are protected under Clauses (3)–(6)."
            ),
            relatedArticles = listOf("Art. 14", "Art. 16", "Art. 17"),
            landmarkJudgments = listOf("State of Madras v. Champakam Dorairajan (1951)", "Indra Sawhney v. Union of India (1992)", "Janhit Abhiyan v. Union of India (2022)")
        ),
        ConstitutionArticle(
            id = "art_19",
            number = "19",
            title = "Protection of certain rights regarding freedom of speech, etc.",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "All citizens shall have the right—(a) to freedom of speech and expression; (b) to assemble peaceably and without arms; (c) to form associations or unions; (d) to move freely throughout the territory of India; (e) to reside and settle in any part; (g) to practise any profession, or carry on any occupation, trade or business—subject to reasonable restrictions under clauses (2)–(6).",
            simpleExplanation = "Protects six essential civil freedoms exclusively for Indian citizens. These rights are not absolute: Parliament/States can impose 'reasonable restrictions' on narrow grounds like public order, sovereignty, morality, defamation, or security.",
            practicalExamples = listOf(
                "Citizens have the right to peaceful protest without arms, subject to traffic and public-order regulations.",
                "Accessing the internet to express opinion or run a livelihood is protected under Art. 19(1)(a) and (g) (Anuradha Bhasin)."
            ),
            relatedArticles = listOf("Art. 14", "Art. 20", "Art. 21"),
            landmarkJudgments = listOf("Romesh Thappar v. State of Madras (1950)", "Shreya Singhal v. Union of India (2015)", "Anuradha Bhasin v. Union of India (2020)"),
            isPopular = true
        ),
        ConstitutionArticle(
            id = "art_20",
            number = "20",
            title = "Protection in respect of conviction for offences",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "(1) No ex-post-facto criminal law. (2) No person shall be prosecuted and punished for the same offence more than once (double jeopardy). (3) No person accused of any offence shall be compelled to be a witness against himself.",
            simpleExplanation = "Shields accused persons against retroactive criminal penalties, repeated prosecution for the same offence, and coerced self-incrimination. Cannot be suspended even during a National Emergency (44th Amendment).",
            practicalExamples = listOf(
                "A person cannot be punished under a law that increased the prison term after the act was committed.",
                "Involuntary narco-analysis or polygraph tests violate the protection against self-incrimination (Selvi v. State of Karnataka)."
            ),
            relatedArticles = listOf("Art. 21", "Art. 22", "Art. 359"),
            landmarkJudgments = listOf("Selvi v. State of Karnataka (2010)", "Maqbool Hussain v. State of Bombay (1953)")
        ),
        ConstitutionArticle(
            id = "art_21",
            number = "21",
            title = "Protection of life and personal liberty",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "No person shall be deprived of his life or personal liberty except according to procedure established by law.",
            simpleExplanation = "The heart of Indian constitutional jurisprudence. Since Maneka Gandhi (1978), 'procedure established by law' must be fair, just, and reasonable—not arbitrary. Courts interpret 'life' to mean life with human dignity.",
            practicalExamples = listOf(
                "Right to Privacy, including informational privacy, flows directly from Article 21 (K.S. Puttaswamy, 2017).",
                "Right to clean air/water, speedy trial, shelter, livelihood, and free legal aid have all been recognized under Article 21."
            ),
            relatedArticles = listOf("Art. 14", "Art. 19", "Art. 21A", "Art. 22", "Art. 32"),
            landmarkJudgments = listOf("Maneka Gandhi v. Union of India (1978)", "K.S. Puttaswamy v. Union of India (2017)", "Francis Coralie Mullin (1981)"),
            isPopular = true
        ),
        ConstitutionArticle(
            id = "art_21a",
            number = "21A",
            title = "Right to education",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "The State shall provide free and compulsory education to all children of the age of six to fourteen years in such manner as the State may, by law, determine.",
            simpleExplanation = "Added by the 86th Amendment (2002) and operationalized via the Right of Children to Free and Compulsory Education Act, 2009.",
            practicalExamples = listOf(
                "Neighborhood government schools cannot charge tuition or capitation fees for children aged 6–14.",
                "Private unaided schools reserve 25% of entry-level seats for economically weaker/disadvantaged children."
            ),
            relatedArticles = listOf("Art. 21", "Art. 45", "Art. 51A(k)"),
            landmarkJudgments = listOf("Mohini Jain v. State of Karnataka (1992)", "Unni Krishnan v. State of Andhra Pradesh (1993)")
        ),
        ConstitutionArticle(
            id = "art_22",
            number = "22",
            title = "Protection against arrest and detention",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "Guarantees an arrested person the right to be informed of grounds of arrest, consult a legal practitioner of choice, and be produced before the nearest Magistrate within 24 hours (excluding journey time), subject to specific preventive detention safeguards.",
            simpleExplanation = "Prevents unlawful police custody and arbitrary arrest by requiring judicial oversight within 24 hours and early access to legal counsel.",
            practicalExamples = listOf(
                "Arresting officers must inform the arrestee of grounds of arrest promptly (see D.K. Basu guidelines and BNSS safeguards).",
                "No person can remain in police custody past 24 hours without Magistrate authorization."
            ),
            relatedArticles = listOf("Art. 20", "Art. 21", "BNSS Sec. 47 & 58"),
            landmarkJudgments = listOf("D.K. Basu v. State of West Bengal (1997)", "Pankaj Bansal v. Union of India (2023)")
        ),
        ConstitutionArticle(
            id = "art_32",
            number = "32",
            title = "Remedies for enforcement of Fundamental Rights",
            part = "Part III",
            category = "Fundamental Rights",
            originalText = "Guarantees the right to move the Supreme Court by appropriate proceedings for enforcement of Part III rights. The Supreme Court may issue directions, orders, or writs including habeas corpus, mandamus, prohibition, quo warranto, and certiorari.",
            simpleExplanation = "Dr. B.R. Ambedkar called Article 32 the 'heart and soul' of the Constitution. It makes Fundamental Rights practically enforceable rather than mere promises on paper.",
            practicalExamples = listOf(
                "A writ of Habeas Corpus compels production of a person allegedly detained illegally.",
                "Public Interest Litigations (PILs) allow citizens to approach courts for systemic rights violations affecting vulnerable groups."
            ),
            relatedArticles = listOf("Art. 13", "Art. 21", "Art. 226"),
            landmarkJudgments = listOf("Romesh Thappar v. State of Madras (1950)", "L. Chandra Kumar v. Union of India (1997)"),
            isPopular = true
        ),
        ConstitutionArticle(
            id = "art_39a",
            number = "39A",
            title = "Equal justice and free legal aid",
            part = "Part IV",
            category = "Directive Principles (DPSP)",
            originalText = "The State shall secure that the operation of the legal system promotes justice, on a basis of equal opportunity, and shall, in particular, provide free legal aid, by suitable legislation or schemes, to ensure opportunities for securing justice are not denied by reason of economic or other disabilities.",
            simpleExplanation = "Added by the 42nd Amendment (1976). Though a Directive Principle, it led to the Legal Services Authorities Act, 1987 establishing NALSA, SLSAs, and Lok Adalats.",
            practicalExamples = listOf(
                "Indigent accused persons are provided free defence counsel at State expense.",
                "Lok Adalats resolve pending civil and compoundable disputes without court fees."
            ),
            relatedArticles = listOf("Art. 14", "Art. 21", "Art. 22"),
            landmarkJudgments = listOf("Hussainara Khatoon v. State of Bihar (1979)", "Khatri v. State of Bihar (1981)")
        ),
        ConstitutionArticle(
            id = "art_44",
            number = "44",
            title = "Uniform civil code for the citizens",
            part = "Part IV",
            category = "Directive Principles (DPSP)",
            originalText = "The State shall endeavour to secure for the citizens a uniform civil code throughout the territory of India.",
            simpleExplanation = "A Directive Principle urging the State to harmonize personal laws (marriage, divorce, succession, adoption) into a common framework, balanced carefully with religious freedom under Article 25.",
            practicalExamples = listOf(
                "Because DPSPs are non-justiciable under Art. 37, courts cannot force Parliament to enact a UCC, though they have discussed its desirability.",
                "Goa operates a Portuguese-era uniform family law regime."
            ),
            relatedArticles = listOf("Art. 25", "Art. 37", "Art. 14"),
            landmarkJudgments = listOf("Mohd. Ahmed Khan v. Shah Bano Begum (1985)", "Sarla Mudgal v. Union of India (1995)")
        ),
        ConstitutionArticle(
            id = "art_51a",
            number = "51A",
            title = "Fundamental Duties",
            part = "Part IVA",
            category = "Fundamental Duties",
            originalText = "Lists eleven fundamental duties of every citizen, including abiding by the Constitution and respecting the National Flag and Anthem, cherishing freedom-struggle ideals, protecting sovereignty and integrity, promoting harmony, safeguarding public property, protecting the environment, and developing scientific temper.",
            simpleExplanation = "Added by the 42nd Amendment (1976) with an eleventh duty (education of children aged 6–14) added by the 86th Amendment (2002). While not directly enforceable by courts on their own, courts use them to interpret laws and measure reasonableness.",
            practicalExamples = listOf(
                "Protecting forests, lakes, rivers, and wildlife reinforces environmental legislation.",
                "Parents/guardians providing opportunities for elementary education complements Art. 21A."
            ),
            relatedArticles = listOf("Art. 21A", "Art. 48A"),
            landmarkJudgments = listOf("AIIMS Students' Union v. AIIMS (2001)", "M.C. Mehta v. Union of India (1988)")
        ),
        ConstitutionArticle(
            id = "art_124",
            number = "124",
            title = "Establishment and constitution of Supreme Court",
            part = "Part V",
            category = "Judiciary",
            originalText = "Provides for the Supreme Court of India consisting of the Chief Justice of India and such number of other Judges as Parliament prescribes by law, along with appointment qualifications and removal only by impeachment for proved misbehaviour or incapacity.",
            simpleExplanation = "Establishes India's apex court and guarantees judicial independence through fixed tenure, difficult impeachment procedures, and insulation from routine legislative interference.",
            practicalExamples = listOf(
                "Following the Three Judges Cases and NJAC judgment (2015), appointments currently follow the Collegium system.",
                "A Supreme Court judge holds office until age 65."
            ),
            relatedArticles = listOf("Art. 136", "Art. 141", "Art. 142", "Art. 214"),
            landmarkJudgments = listOf("Supreme Court Advocates-on-Record Assn. v. Union of India (1993 & 2015)")
        ),
        ConstitutionArticle(
            id = "art_141",
            number = "141",
            title = "Law declared by Supreme Court binding on all courts",
            part = "Part V",
            category = "Judiciary",
            originalText = "The law declared by the Supreme Court shall be binding on all courts within the territory of India.",
            simpleExplanation = "Codifies the doctrine of judicial precedent (stare decisis) in India. Every High Court and trial court must follow the ratio decidendi laid down by the Supreme Court.",
            practicalExamples = listOf(
                "Guidelines in Vishaka (1997) operated as binding law until Parliament enacted the POSH Act, 2013.",
                "High Courts may distinguish facts but cannot disregard a clear Supreme Court holding."
            ),
            relatedArticles = listOf("Art. 124", "Art. 142", "Art. 144"),
            landmarkJudgments = listOf("Vishaka v. State of Rajasthan (1997)", "Bengal Immunity Co. v. State of Bihar (1955)")
        ),
        ConstitutionArticle(
            id = "art_226",
            number = "226",
            title = "Power of High Courts to issue certain writs",
            part = "Part VI",
            category = "Judiciary",
            originalText = "Empowers every High Court, throughout the territories in relation to which it exercises jurisdiction, to issue directions, orders, or writs for the enforcement of Fundamental Rights AND 'for any other purpose'.",
            simpleExplanation = "High Courts enjoy a broader writ jurisdiction than the Supreme Court under Art. 32 because they can protect both Fundamental Rights and ordinary statutory/legal rights.",
            practicalExamples = listOf(
                "Challenging a flawed public tender process or illegal administrative levy directly before the State High Court.",
                "Even service or contractual disputes involving State instrumentality may seek High Court writ relief."
            ),
            relatedArticles = listOf("Art. 32", "Art. 227", "Art. 136"),
            landmarkJudgments = listOf("L. Chandra Kumar v. Union of India (1997)", "Whirlpool Corp. v. Registrar of Trade Marks (1998)")
        ),
        ConstitutionArticle(
            id = "art_254",
            number = "254",
            title = "Inconsistency between Union and State laws",
            part = "Part XI",
            category = "Union & State Government",
            originalText = "If a State law on a Concurrent List subject is repugnant to a law made by Parliament, the Parliamentary law prevails—unless the State law received Presidential assent, in which case it prevails in that State (subject to Parliament's later override).",
            simpleExplanation = "Resolves federal clashes over List III (Concurrent List) subjects like education, criminal law, and contracts through the doctrine of repugnancy.",
            practicalExamples = listOf(
                "If a State inserts a harsher or conflicting rule on a Concurrent List matter already covered by Parliament without Presidential assent, the central law wins.",
                "State amendments receiving Presidential assent under Art. 254(2) operate locally unless superseded by later Parliamentary law."
            ),
            relatedArticles = listOf("Art. 245", "Art. 246", "Seventh Schedule"),
            landmarkJudgments = listOf("M. Karunanidhi v. Union of India (1979)", "Hoechst Pharmaceuticals v. State of Bihar (1983)")
        ),
        ConstitutionArticle(
            id = "art_300a",
            number = "300A",
            title = "Persons not to be deprived of property save by authority of law",
            part = "Part XII",
            category = "Union & State Government",
            originalText = "No person shall be deprived of his property save by authority of law.",
            simpleExplanation = "Following the 44th Amendment (1978), the Right to Property shifted from Part III to Article 300A. It is no longer a Fundamental Right, but remains a vital constitutional and human right prohibiting executive confiscation without a valid statute.",
            practicalExamples = listOf(
                "The government cannot seize private farmland for a highway purely by executive memo without following statutory acquisition law and compensation.",
                "Courts examine fairness, notice, hearing, and public purpose before upholding deprivation of property."
            ),
            relatedArticles = listOf("Art. 14", "Art. 21", "Art. 31A"),
            landmarkJudgments = listOf("K.T. Plantation Pvt. Ltd. v. State of Karnataka (2011)", "Kolkata Municipal Corp. v. Bimal Kumar Shah (2024)")
        ),
        ConstitutionArticle(
            id = "art_368",
            number = "368",
            title = "Power of Parliament to amend the Constitution",
            part = "Part XX",
            category = "Constitutional Amendments",
            originalText = "Sets out Parliament's constituent power to amend by way of addition, variation, or repeal via special majority (and ratification by at least half the State legislatures for specified federal provisions).",
            simpleExplanation = "Allows the Constitution to evolve over time—yet after Kesavananda Bharati (1973), Parliament cannot alter or destroy the 'Basic Structure' of the Constitution.",
            practicalExamples = listOf(
                "Federal amendments like GST (101st Amendment) required ratification by half of India's State Legislatures.",
                "Amendments attempting to abolish judicial review or free elections can be struck down under the Basic Structure doctrine."
            ),
            relatedArticles = listOf("Art. 13", "Art. 32", "Art. 141"),
            landmarkJudgments = listOf("Kesavananda Bharati v. State of Kerala (1973)", "Minerva Mills v. Union of India (1980)"),
            isPopular = true
        )
    )
}
