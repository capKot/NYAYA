package com.example.data

object BharatiyaCodesData {
    val statutes: List<IndianStatute> = listOf(
        // CRIMINAL LAW — NEW SANHITAS (EFFECTIVE 1 JULY 2024)
        IndianStatute(
            id = "bns_2023",
            shortName = "BNS 2023",
            fullName = "Bharatiya Nyaya Sanhita, 2023",
            year = "2023",
            category = StatuteCategory.CRIMINAL,
            status = LawStatus.ENACTED,
            statusNote = "In force since 1 July 2024 · Replaced IPC, 1860",
            summary = "India's modernized substantive criminal code defining offences and punishments, introducing community service, offences against women/children, organized crime, and zero-redundancy reorganization into 358 sections.",
            source = "India Code / e-Gazette of India",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "bns_4",
                    statuteId = "bns_2023",
                    sectionNumber = "Section 4",
                    title = "Punishments (incl. Community Service)",
                    explanation = "Enumerates punishments including death, imprisonment for life, rigorous/simple imprisonment, forfeiture, fine, and—newly—community service for petty offences.",
                    example = "First-time petty theft under ₹5,000 may attract community service if stolen property is restored.",
                    correspondingOldLaw = "Replaced IPC Sec. 53",
                    citation = "Sec. 4, Bharatiya Nyaya Sanhita, 2023"
                ),
                StatuteSection(
                    id = "bns_103",
                    statuteId = "bns_2023",
                    sectionNumber = "Section 103",
                    title = "Punishment for murder",
                    explanation = "Prescribes death or life imprisonment plus fine for murder; Clause (2) separately addresses mob lynching murder by a group of five or more on specified discriminatory grounds.",
                    example = "A planned fatal assault causing death is prosecuted under Sec. 103(1) BNS.",
                    correspondingOldLaw = "Replaced IPC Sec. 302",
                    relatedJudgments = listOf("Bachan Singh v. State of Punjab (1980)"),
                    citation = "Sec. 103, Bharatiya Nyaya Sanhita, 2023"
                ),
                StatuteSection(
                    id = "bns_111",
                    statuteId = "bns_2023",
                    sectionNumber = "Section 111",
                    title = "Organised crime",
                    explanation = "Introduces a dedicated national statutory offence targeting continuing unlawful activity by syndicates including extortion, cybercrimes, trafficking, and economic offences.",
                    example = "Repeated syndicate-run extortion rackets are prosecuted under Sec. 111.",
                    correspondingOldLaw = "New provision (no IPC equivalent)",
                    citation = "Sec. 111, Bharatiya Nyaya Sanhita, 2023"
                ),
                StatuteSection(
                    id = "bns_318",
                    statuteId = "bns_2023",
                    sectionNumber = "Section 318",
                    title = "Cheating",
                    explanation = "Criminalizes fraudulently or dishonestly deceiving any person to induce delivery of property or consent to retain property.",
                    example = "Promising non-existent investment returns with dishonest intent from inception attracts Sec. 318(4).",
                    correspondingOldLaw = "Replaced IPC Sec. 415–420",
                    citation = "Sec. 318, Bharatiya Nyaya Sanhita, 2023"
                )
            )
        ),
        IndianStatute(
            id = "bnss_2023",
            shortName = "BNSS 2023",
            fullName = "Bharatiya Nagarik Suraksha Sanhita, 2023",
            year = "2023",
            category = StatuteCategory.CRIMINAL,
            status = LawStatus.ENACTED,
            statusNote = "In force since 1 July 2024 · Replaced CrPC, 1973",
            summary = "Governs criminal procedure, investigation timelines, FIRs, bail, electronic summons, forensic mandates, and trials across India with 531 sections.",
            source = "India Code / e-Gazette of India",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "bnss_173",
                    statuteId = "bnss_2023",
                    sectionNumber = "Section 173",
                    title = "Zero FIR & e-FIR registration",
                    explanation = "Statutorily recognizes Zero FIR (filing at any police station irrespective of jurisdiction) and electronic FIR communication (requiring signature within 3 days).",
                    example = "A traveller robbed on a highway can lodge a Zero FIR at the nearest station, later transferred to the jurisdictional station.",
                    correspondingOldLaw = "Replaced CrPC Sec. 154",
                    relatedJudgments = listOf("Lalita Kumari v. Govt. of UP (2014)"),
                    citation = "Sec. 173, Bharatiya Nagarik Suraksha Sanhita, 2023"
                ),
                StatuteSection(
                    id = "bnss_176",
                    statuteId = "bnss_2023",
                    sectionNumber = "Section 176(3)",
                    title = "Mandatory forensic visit",
                    explanation = "Mandates collection of forensic evidence by a forensic expert for offences punishable by imprisonment of 7 years or more, with videography of the process.",
                    example = "Serious felony crime scenes must be examined by forensic teams with documented digital capture.",
                    correspondingOldLaw = "Enhanced from CrPC Sec. 157",
                    citation = "Sec. 176(3), BNSS, 2023"
                ),
                StatuteSection(
                    id = "bnss_530",
                    statuteId = "bnss_2023",
                    sectionNumber = "Section 530",
                    title = "Trials & inquiries in electronic mode",
                    explanation = "Authorizes audio-video electronic proceedings for summons, witness examination, inquiries, and trials.",
                    example = "An expert witness stationed in another city may depose via court-approved video conference.",
                    correspondingOldLaw = "New digital-first provision",
                    citation = "Sec. 530, BNSS, 2023"
                )
            )
        ),
        IndianStatute(
            id = "bsa_2023",
            shortName = "BSA 2023",
            fullName = "Bharatiya Sakshya Adhiniyam, 2023",
            year = "2023",
            category = StatuteCategory.CRIMINAL,
            status = LawStatus.ENACTED,
            statusNote = "In force since 1 July 2024 · Replaced IEA, 1872",
            summary = "Modernizes rules of evidence in Indian courts across 170 sections, giving electronic and digital records primary evidentiary equivalence subject to standardized admissibility certificates.",
            source = "India Code / e-Gazette of India",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "bsa_61",
                    statuteId = "bsa_2023",
                    sectionNumber = "Section 61",
                    title = "Electronic or digital record equivalence",
                    explanation = "Clarifies that an electronic or digital record carries the same legal effect, validity, and enforceability as paper records.",
                    example = "Verified emails, server logs, and digital messages cannot be rejected merely because they are electronic.",
                    correspondingOldLaw = "New unified rule (expanded IEA)",
                    citation = "Sec. 61, Bharatiya Sakshya Adhiniyam, 2023"
                ),
                StatuteSection(
                    id = "bsa_63",
                    statuteId = "bsa_2023",
                    sectionNumber = "Section 63",
                    title = "Admissibility of electronic records",
                    explanation = "Prescribes certificate requirements (signed by custodian and expert in Schedule format, including hash value) for secondary electronic records.",
                    example = "CCTV exports or smartphone screenshots submitted as secondary proof require a Sec. 63(4) certificate.",
                    correspondingOldLaw = "Replaced IEA Sec. 65B",
                    relatedJudgments = listOf("Arjun Panditrao Khotkar v. Kailash Kushanrao Gorantyal (2020)"),
                    citation = "Sec. 63, BSA, 2023"
                )
            )
        ),
        // HISTORICAL / REPEALED COLONIAL CODES (CLEARLY DISTINGUISHED)
        IndianStatute(
            id = "ipc_1860_repealed",
            shortName = "IPC 1860",
            fullName = "Indian Penal Code, 1860",
            year = "1860",
            category = StatuteCategory.CRIMINAL,
            status = LawStatus.REPEALED,
            statusNote = "Repealed on 1 July 2024 · Replaced by BNS 2023 (continues for pre-July 2024 offences)",
            summary = "Historical criminal code governing substantive offences for 164 years. Maintained in NYAYA strictly for historical reference, pending legacy trials, and comparative study with BNS 2023.",
            source = "India Code Archives",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "ipc_302",
                    statuteId = "ipc_1860_repealed",
                    sectionNumber = "Section 302",
                    title = "Punishment for murder (Repealed)",
                    explanation = "Legacy murder punishment provision applicable to offences committed prior to 1 July 2024.",
                    example = "Still referenced when reading pre-2024 Supreme Court judgments such as Bachan Singh.",
                    correspondingOldLaw = "Superseded by BNS Sec. 103",
                    citation = "Sec. 302, IPC, 1860 (Repealed)"
                )
            )
        ),
        // CIVIL LAW
        IndianStatute(
            id = "cpc_1908",
            shortName = "CPC 1908",
            fullName = "Code of Civil Procedure, 1908",
            year = "1908",
            category = StatuteCategory.CIVIL,
            status = LawStatus.AMENDED,
            statusNote = "Active · Amended notably in 1999, 2002 & Commercial Courts Act, 2015",
            summary = "Comprehensive procedural statute governing civil suits, jurisdiction, pleadings, injunctions, decrees, appeals, and execution.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "cpc_11",
                    statuteId = "cpc_1908",
                    sectionNumber = "Section 11",
                    title = "Res Judicata",
                    explanation = "Bars courts from re-trying an issue that has already been directly and substantially heard and finally decided between the same parties by a competent court.",
                    example = "Once a title suit between A and B is finally decided, A cannot re-file the same title claim to harass B.",
                    citation = "Sec. 11, Code of Civil Procedure, 1908"
                ),
                StatuteSection(
                    id = "cpc_o39",
                    statuteId = "cpc_1908",
                    sectionNumber = "Order XXXIX R. 1–2",
                    title = "Temporary injunctions",
                    explanation = "Allows civil courts to freeze status quo temporarily during suit pendency upon proving prima facie case, balance of convenience, and irreparable injury.",
                    example = "Stopping unlawful demolition of disputed property until final adjudication.",
                    citation = "Order 39 Rules 1–2, CPC, 1908"
                )
            )
        ),
        IndianStatute(
            id = "contract_1872",
            shortName = "ICA 1872",
            fullName = "Indian Contract Act, 1872",
            year = "1872",
            category = StatuteCategory.CIVIL,
            status = LawStatus.ENACTED,
            statusNote = "Active · Core foundation of Indian commercial law",
            summary = "Defines formation, free consent, consideration, void/voidable agreements, breach, indemnity, guarantee, bailment, pledge, and agency.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "ica_10",
                    statuteId = "contract_1872",
                    sectionNumber = "Section 10",
                    title = "What agreements are contracts",
                    explanation = "An agreement becomes an enforceable contract when made by free consent of competent parties, for lawful consideration, with lawful object, and not expressly declared void.",
                    example = "An online purchase made by a major with transparent pricing and lawful goods satisfies Sec. 10.",
                    relatedJudgments = listOf("Mohori Bibee v. Dharmodas Ghose (1903)"),
                    citation = "Sec. 10, Indian Contract Act, 1872"
                ),
                StatuteSection(
                    id = "ica_15",
                    statuteId = "contract_1872",
                    sectionNumber = "Section 15 & 19",
                    title = "Coercion & voidable agreements",
                    explanation = "Committing or threatening to commit any act forbidden by criminal law to force someone into an agreement renders consent unfree and makes the contract voidable at the coerced party's option.",
                    example = "Signing over land deeds under threat of physical harm lets the signatory rescind the contract under Sec. 19.",
                    citation = "Sec. 15 & 19, Indian Contract Act, 1872"
                )
            )
        ),
        IndianStatute(
            id = "tpa_1882",
            shortName = "TPA 1882",
            fullName = "Transfer of Property Act, 1882",
            year = "1882",
            category = StatuteCategory.CIVIL,
            status = LawStatus.ENACTED,
            statusNote = "Active",
            summary = "Regulates transfers of immovable and movable property between living persons (inter vivos), including sale, mortgage, lease, exchange, and gift.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "tpa_54",
                    statuteId = "tpa_1882",
                    sectionNumber = "Section 54",
                    title = "Sale of immovable property",
                    explanation = "Transfer of tangible immovable property valued at ₹100 or upwards requires a registered instrument; a mere contract for sale does not create ownership interest.",
                    example = "An unregistered sale agreement alone cannot transfer legal title to a residential flat.",
                    citation = "Sec. 54, Transfer of Property Act, 1882"
                )
            )
        ),
        IndianStatute(
            id = "sra_1963",
            shortName = "SRA 1963",
            fullName = "Specific Relief Act, 1963",
            year = "1963",
            category = StatuteCategory.CIVIL,
            status = LawStatus.AMENDED,
            statusNote = "Active · Significantly amended in 2018 (substituted performance)",
            summary = "Provides equitable civil remedies including specific performance of contracts, recovery of possession, rectification, cancellation, and perpetual injunctions.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "sra_10",
                    statuteId = "sra_1963",
                    sectionNumber = "Section 10",
                    title = "Specific performance (2018 Amendment)",
                    explanation = "After 2018, specific performance is generally enforced as a rule rather than a purely discretionary exception, subject to statutory bars under Sec. 11(2), 14, and 16.",
                    example = "Courts may direct execution of a unique land-sale contract rather than awarding mere cash damages.",
                    citation = "Sec. 10, Specific Relief Act, 1963"
                )
            )
        ),
        IndianStatute(
            id = "limitation_1963",
            shortName = "Limitation 1963",
            fullName = "Limitation Act, 1963",
            year = "1963",
            category = StatuteCategory.CIVIL,
            status = LawStatus.ENACTED,
            statusNote = "Active",
            summary = "Fixes time limits for filing suits, appeals, and applications to ensure legal finality and prevent stale claims (vigilantibus non dormientibus jura subveniunt).",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "lim_5",
                    statuteId = "limitation_1963",
                    sectionNumber = "Section 5",
                    title = "Condonation of delay",
                    explanation = "Permits courts to admit appeals or applications (not original suits) beyond prescribed period if 'sufficient cause' is shown.",
                    example = "A bona fide medical emergency may justify condoning a modest delay in filing a civil appeal.",
                    citation = "Sec. 5, Limitation Act, 1963"
                )
            )
        ),
        // OTHER IMPORTANT LAWS
        IndianStatute(
            id = "it_act_2000",
            shortName = "IT Act 2000",
            fullName = "Information Technology Act, 2000",
            year = "2000",
            category = StatuteCategory.OTHER,
            status = LawStatus.AMENDED,
            statusNote = "Active · Sec. 66A struck down in Shreya Singhal (2015)",
            summary = "Provides legal recognition for electronic commerce, digital signatures, intermediary safe harbour, and cybercrime offences.",
            source = "India Code / MeitY",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "it_66a",
                    statuteId = "it_act_2000",
                    sectionNumber = "Section 66A (Struck Down)",
                    title = "Offensive messages (Unconstitutional)",
                    explanation = "Previously criminalized 'offensive' online messages. Struck down entirely by the Supreme Court in 2015 as vague and chilling free speech under Art. 19(1)(a).",
                    example = "No citizen may be prosecuted or arrested under Sec. 66A; authorities must obey Shreya Singhal.",
                    relatedJudgments = listOf("Shreya Singhal v. Union of India (2015)"),
                    citation = "Sec. 66A, IT Act, 2000 (Struck Down)"
                ),
                StatuteSection(
                    id = "it_79",
                    statuteId = "it_act_2000",
                    sectionNumber = "Section 79",
                    title = "Intermediary safe harbour",
                    explanation = "Shields online platforms from liability for third-party content provided they follow statutory due diligence and takedown rules.",
                    example = "Platforms lose safe harbour only if they fail to act upon lawful court/government takedown orders.",
                    citation = "Sec. 79, IT Act, 2000"
                )
            )
        ),
        IndianStatute(
            id = "cpa_2019",
            shortName = "CPA 2019",
            fullName = "Consumer Protection Act, 2019",
            year = "2019",
            category = StatuteCategory.OTHER,
            status = LawStatus.ENACTED,
            statusNote = "Active · Replaced CPA, 1986",
            summary = "Strengthens consumer rights with e-commerce regulation, product liability, the Central Consumer Protection Authority (CCPA), mediation, and e-filing.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "cpa_2_9",
                    statuteId = "cpa_2019",
                    sectionNumber = "Section 2(9)",
                    title = "Six core consumer rights",
                    explanation = "Protects the rights to safety, information, choice, hearing, redressal, and consumer awareness.",
                    example = "Consumers can file complaints online against defective goods or misleading advertisements on e-commerce sites.",
                    citation = "Sec. 2(9), Consumer Protection Act, 2019"
                )
            )
        ),
        IndianStatute(
            id = "rti_2005",
            shortName = "RTI Act 2005",
            fullName = "Right to Information Act, 2005",
            year = "2005",
            category = StatuteCategory.OTHER,
            status = LawStatus.AMENDED,
            statusNote = "Active · Amended 2019 & DPDP Act 2023 impact on Sec. 8(1)(j)",
            summary = "Empowers citizens to seek information from public authorities within 30 days (48 hours for life and liberty) to promote transparency and accountability.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "rti_7",
                    statuteId = "rti_2005",
                    sectionNumber = "Section 7(1)",
                    title = "Time limit for disposal",
                    explanation = "Public Information Officers must provide information within 30 days, or 48 hours if the request concerns life or liberty of a person.",
                    example = "Requesting certified public road-repair expenditure records from a municipal authority.",
                    citation = "Sec. 7(1), RTI Act, 2005"
                )
            )
        ),
        IndianStatute(
            id = "dv_2005",
            shortName = "PWDVA 2005",
            fullName = "Protection of Women from Domestic Violence Act, 2005",
            year = "2005",
            category = StatuteCategory.OTHER,
            status = LawStatus.ENACTED,
            statusNote = "Active",
            summary = "Provides swift civil remedies—protection orders, residence orders, monetary relief, and custody—for women facing physical, emotional, sexual, or economic abuse in a domestic relationship.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "dv_17",
                    statuteId = "dv_2005",
                    sectionNumber = "Section 17",
                    title = "Right to reside in shared household",
                    explanation = "Protects an aggrieved woman's right to live in the shared household regardless of legal title or ownership.",
                    example = "A Magistrate can restrain eviction of a wife from her shared matrimonial residence pending proceedings.",
                    relatedJudgments = listOf("Satish Chander Ahuja v. Sneha Ahuja (2020)"),
                    citation = "Sec. 17, PWDVA, 2005"
                )
            )
        ),
        IndianStatute(
            id = "hma_1955",
            shortName = "HMA 1955",
            fullName = "Hindu Marriage Act, 1955",
            year = "1955",
            category = StatuteCategory.OTHER,
            status = LawStatus.AMENDED,
            statusNote = "Active",
            summary = "Codifies marriage conditions, restitution of conjugal rights, judicial separation, divorce, and maintenance for Hindus, Buddhists, Jains, and Sikhs.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "hma_5",
                    statuteId = "hma_1955",
                    sectionNumber = "Section 5",
                    title = "Conditions for valid marriage",
                    explanation = "Specifies monogamy, sound mind, minimum age (21 for groom, 18 for bride), and absence of prohibited/sapinda degrees unless custom permits.",
                    example = "Violation of monogamy under Sec. 5(i) renders a second marriage void under Sec. 11.",
                    citation = "Sec. 5, Hindu Marriage Act, 1955"
                )
            )
        ),
        IndianStatute(
            id = "sma_1954",
            shortName = "SMA 1954",
            fullName = "Special Marriage Act, 1954",
            year = "1954",
            category = StatuteCategory.OTHER,
            status = LawStatus.ENACTED,
            statusNote = "Active",
            summary = "Secular civil marriage framework enabling Indian citizens (regardless of religion or caste) to solemnize and register marriage before a Marriage Officer.",
            source = "India Code",
            lastVerified = "24 Dec 2026",
            sections = listOf(
                StatuteSection(
                    id = "sma_4",
                    statuteId = "sma_1954",
                    sectionNumber = "Section 4",
                    title = "Conditions for civil marriage",
                    explanation = "Permits marriage between any two persons without religious conversion, subject to age, consent, monogamy, and notice procedures.",
                    example = "An inter-faith couple may marry directly under the secular SMA without changing their faith.",
                    citation = "Sec. 4, Special Marriage Act, 1954"
                )
            )
        )
    )
}
