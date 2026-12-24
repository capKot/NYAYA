package com.example.data

object HypotheticalsAndNewsData {
    val hypotheticals: List<LegalHypothetical> = listOf(
        LegalHypothetical(
            id = "hyp_judicial_review",
            question = "What if Parliament attempts to remove judicial review?",
            category = "Constitutional Law",
            scenarioSummary = "Suppose Parliament passes a Constitutional Amendment stating that no court—including the Supreme Court or High Courts—may review the validity of any enacted law or amendment.",
            provisions = listOf("Art. 13", "Art. 32", "Art. 226", "Art. 368"),
            constitutionalPrinciples = listOf("Basic Structure Doctrine", "Separation of Powers", "Rule of Law"),
            possibleArguments = listOf(
                "Challenge: Removing judicial review eliminates the sole guardian enforcing Fundamental Rights and makes Parliament's limited amending power absolute.",
                "Defence: Parliament represents democratic sovereignty and may seek to prevent policy delays by unelected judges."
            ),
            relevantJudgments = listOf(
                "Kesavananda Bharati v. State of Kerala (1973)",
                "Minerva Mills v. Union of India (1980)",
                "L. Chandra Kumar v. Union of India (1997)"
            ),
            possibleOutcomes = listOf(
                "Likely outcome under settled law: The amendment ousting Articles 32/226 review would be struck down as violating the Basic Structure.",
                "Nuance: Courts distinguish total ouster (invalid) from alternative tribunal layers where High Court/Supreme Court judicial review remains intact."
            )
        ),
        LegalHypothetical(
            id = "hyp_centre_state_conflict",
            question = "What if a State passes a law conflicting with a Central law?",
            category = "Federalism",
            scenarioSummary = "Suppose a State Legislature passes an enactment on a Concurrent List (List III) subject that contradicts an existing Parliamentary statute on the same point.",
            provisions = listOf("Art. 245", "Art. 246", "Art. 254(1) & (2)", "Seventh Schedule"),
            constitutionalPrinciples = listOf("Doctrine of Repugnancy", "Pith and Substance", "Cooperative Federalism"),
            possibleArguments = listOf(
                "State: The law operates primarily in 'pith and substance' on a State List entry, or only fills gaps not occupied by Parliament.",
                "Union: Both laws occupy the same Concurrent field and cannot be obeyed simultaneously, triggering repugnancy."
            ),
            relevantJudgments = listOf(
                "M. Karunanidhi v. Union of India (1979)",
                "Hoechst Pharmaceuticals v. State of Bihar (1983)"
            ),
            possibleOutcomes = listOf(
                "If no Presidential assent: The Central law prevails to the extent of repugnancy under Art. 254(1).",
                "If reserved and assented by the President under Art. 254(2): The State law prevails within that State, though Parliament may later override it."
            )
        ),
        LegalHypothetical(
            id = "hyp_fr_violated",
            question = "What if a citizen's Fundamental Right is violated?",
            category = "Civil Liberties",
            scenarioSummary = "Suppose a government agency arbitrarily suspends a citizen's license or detains them without informing them of grounds of arrest.",
            provisions = listOf("Art. 14", "Art. 19", "Art. 21", "Art. 22", "Art. 32", "Art. 226"),
            constitutionalPrinciples = listOf("Writ Jurisdiction", "Proportionality", "Principles of Natural Justice"),
            possibleArguments = listOf(
                "Citizen: Arbitrary action without notice, hearing, or statutory backing fails the Golden Triangle fairness test.",
                "Authority: Action was taken for public order/security under an enabling statute with alternate statutory appeal remedies."
            ),
            relevantJudgments = listOf(
                "Maneka Gandhi v. Union of India (1978)",
                "D.K. Basu v. State of West Bengal (1997)",
                "Pankaj Bansal v. Union of India (2023)"
            ),
            possibleOutcomes = listOf(
                "Court may issue a writ of Habeas Corpus (for unlawful detention), Certiorari (quashing arbitrary orders), or Mandamus (compelling legal duty).",
                "In exceptional cases of gross rights breach, public-law compensation may also be awarded."
            )
        ),
        LegalHypothetical(
            id = "hyp_contract_coercion",
            question = "What if a contract is signed under coercion?",
            category = "Contract Law",
            scenarioSummary = "Suppose A threatens B with unlawful harm or criminal acts to compel B to sign a property transfer deed at far below market value.",
            provisions = listOf("Sec. 14, 15, 19 & 72, Indian Contract Act, 1872", "Sec. 351 BNS 2023"),
            constitutionalPrinciples = listOf("Free Consent", "Voidable vs Void Agreements", "Restitution"),
            possibleArguments = listOf(
                "Claimant (B): Consent was obtained via coercion; the contract is voidable and benefits must be restored.",
                "Counterparty (A): Claims negotiation was lawful commercial pressure rather than an act forbidden by criminal law."
            ),
            relevantJudgments = listOf("Ranganayakamma v. Alwar Setti (1889)", "Chikham Ammiraju v. Chikham Seshamma (1917)"),
            possibleOutcomes = listOf(
                "If coercion is proved: B may elect to rescind the contract, recover money/property paid under Sec. 72, or affirm it voluntarily.",
                "Note: Criminal intimidation/coercion is independently investigated under BNS if proven."
            )
        ),
        LegalHypothetical(
            id = "hyp_illegal_evidence",
            question = "What if evidence is obtained illegally?",
            category = "Criminal Evidence",
            scenarioSummary = "Suppose police conduct a search without strictly complying with procedural warrant safeguards and recover physical items or digital chats pointing to an offence.",
            provisions = listOf("Bharatiya Sakshya Adhiniyam, 2023 (Sec. 61 & 63)", "BNSS Sec. 105 & 185", "Art. 20(3) & Art. 21"),
            constitutionalPrinciples = listOf("Relevancy vs Admissibility", "Procedural Fairness", "Self-Incrimination Bar"),
            possibleArguments = listOf(
                "Prosecution: Under traditional Indian evidence jurisprudence, relevancy determines admissibility, though courts scrutinize tainted recovery closely.",
                "Defence: Post-Puttaswamy privacy rights and mandatory BNSS search videography argue against relying on unlawfully obtained or uncertified digital proof."
            ),
            relevantJudgments = listOf(
                "Pooran Mal v. Director of Inspection (1974)",
                "State of Punjab v. Baldev Singh (1999)",
                "Arjun Panditrao Khotkar (2020)"
            ),
            possibleOutcomes = listOf(
                "Unlike the strict U.S. 'fruit of the poisonous tree' rule, Indian courts generally weigh relevance and reliability while discarding proof violating mandatory statutory safeguards (e.g., NDPS Sec. 50) or missing BSA Sec. 63 certificates.",
                "Coerced testimonial confessions to police remain inadmissible."
            )
        )
    )

    val developments: List<LegalDevelopment> = listOf(
        LegalDevelopment(
            id = "dev_new_codes",
            title = "Full Implementation of BNS, BNSS & BSA Criminal Codes",
            category = "Legislation",
            date = "1 Jul 2024 · Verified 24 Dec 2026",
            source = "e-Gazette of India / MHA",
            summary = "Bharatiya Nyaya Sanhita, Bharatiya Nagarik Suraksha Sanhita, and Bharatiya Sakshya Adhiniyam replaced IPC (1860), CrPC (1973), and IEA (1872) for offences registered on or after 1 July 2024, introducing Zero FIR, forensic mandates, and electronic trial provisions.",
            status = LawStatus.ENACTED,
            citation = "Acts 45, 46 & 47 of 2023"
        ),
        LegalDevelopment(
            id = "dev_dpdp",
            title = "Digital Personal Data Protection Act, 2023 Implementation",
            category = "Privacy & Tech Law",
            date = "Verified 24 Dec 2026",
            source = "MeitY / India Code",
            summary = "Establishes consent-based digital data governance, Data Fiduciary obligations, Data Protection Board of India, and citizen rights to access, correct, and erase personal data—building directly upon K.S. Puttaswamy (2017).",
            status = LawStatus.ENACTED,
            citation = "Act 22 of 2023"
        ),
        LegalDevelopment(
            id = "dev_106th_amend",
            title = "106th Constitutional Amendment (Nari Shakti Vandan Adhiniyam)",
            category = "Constitutional Development",
            date = "28 Sep 2023 · Verified 24 Dec 2026",
            source = "e-Gazette of India",
            summary = "Reserves one-third of seats for women in the Lok Sabha, State Legislative Assemblies, and the Legislative Assembly of NCT of Delhi, to take effect following the next census and delimitation exercise.",
            status = LawStatus.AMENDED,
            citation = "Constitution (106th Amendment) Act, 2023"
        ),
        LegalDevelopment(
            id = "dev_electoral_bonds",
            title = "Supreme Court Ruling on Electoral Bonds Scheme",
            category = "Supreme Court Judgment",
            date = "15 Feb 2024 · Verified 24 Dec 2026",
            source = "Supreme Court of India",
            summary = "A 5-judge Constitution Bench unanimously struck down the anonymous Electoral Bonds Scheme as violating voters' right to information under Article 19(1)(a), directing full disclosure of donor details.",
            status = LawStatus.ENACTED,
            citation = "ADR v. Union of India, 2024 INSC 113"
        ),
        LegalDevelopment(
            id = "dev_property_300a",
            title = "Seven Procedural Sub-Rights Under Article 300A",
            category = "Supreme Court Judgment",
            date = "16 May 2024 · Verified 24 Dec 2026",
            source = "Supreme Court of India",
            summary = "Held that valid deprivation of property under Art. 300A requires fair notice, right to be heard, reasoned order, public purpose, fair compensation, efficient procedure, and conclusion within timelines.",
            status = LawStatus.ENACTED,
            citation = "KMC v. Bimal Kumar Shah, 2024 INSC 435"
        )
    )
}
