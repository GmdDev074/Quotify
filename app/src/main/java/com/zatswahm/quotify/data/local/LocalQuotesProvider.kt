package com.zatswahm.quotify.data.local

import com.zatswahm.quotify.model.Quote
import com.zatswahm.quotify.model.QuoteCategory

object LocalQuotesProvider {

    private const val QUOTES_PER_CATEGORY = 520

    private data class CategorySeed(
        val tag: String,
        val displayName: String,
        val description: String
    )

    private val categorySeeds = listOf(
        CategorySeed("inspiration", "Inspiration", "Spark meaningful action"),
        CategorySeed("motivation", "Motivation", "Fuel your drive daily"),
        CategorySeed("mindfulness", "Mindfulness", "Stay present and aware"),
        CategorySeed("gratitude", "Gratitude", "Celebrate the little wins"),
        CategorySeed("courage", "Courage", "Choose bravery over fear"),
        CategorySeed("leadership", "Leadership", "Guide with integrity"),
        CategorySeed("productivity", "Productivity", "Work smarter with focus"),
        CategorySeed("creativity", "Creativity", "Unlock new ideas"),
        CategorySeed("friendship", "Friendship", "Nurture meaningful bonds"),
        CategorySeed("family", "Family", "Cherish your roots"),
        CategorySeed("growth", "Growth", "Evolve into your best self"),
        CategorySeed("spirituality", "Spirituality", "Connect with purpose"),
        CategorySeed("adventure", "Adventure", "Seek new horizons"),
        CategorySeed("purpose", "Purpose", "Live with intention"),
        CategorySeed("focus", "Focus", "Protect your attention"),
        CategorySeed("wellness", "Wellness", "Balance mind and body"),
        CategorySeed("resilience", "Resilience", "Rise after every fall"),
        CategorySeed("empathy", "Empathy", "Lead with understanding"),
        CategorySeed("patience", "Patience", "Trust the unfolding"),
        CategorySeed("learning", "Learning", "Stay curious forever"),
        CategorySeed("balance", "Balance", "Create harmony daily"),
        CategorySeed("dreams", "Dreams", "Visualize bold futures"),
        CategorySeed("confidence", "Confidence", "Believe relentlessly"),
        CategorySeed("compassion", "Compassion", "Be gentle and kind"),
        CategorySeed("innovation", "Innovation", "Challenge the norm"),
        CategorySeed("simplicity", "Simplicity", "Keep what matters"),
        CategorySeed("determination", "Determination", "Finish what you start"),
        CategorySeed("nature", "Nature", "Find calm outdoors"),
        CategorySeed("humor", "Humor", "Laugh through the chaos"),
        CategorySeed("reflection", "Reflection", "Pause and ponder"),
        CategorySeed("perseverance", "Perseverance", "Stay the course"),
        CategorySeed("healing", "Healing", "Restore your energy"),
        CategorySeed("kindness", "Kindness", "Lead with warmth"),
        CategorySeed("peace", "Peace", "Seek quiet victories"),
        CategorySeed("passion", "Passion", "Follow your fire"),
        CategorySeed("mindset", "Mindset", "Thoughts shape reality"),
        CategorySeed("potential", "Potential", "Stretch your limits"),
        CategorySeed("abundance", "Abundance", "Notice what's enough"),
        CategorySeed("vision", "Vision", "See beyond today"),
        CategorySeed("legacy", "Legacy", "Leave a lasting mark"),
        CategorySeed("service", "Service", "Lift others up"),
        CategorySeed("discipline", "Discipline", "Commit to the craft"),
        CategorySeed("clarity", "Clarity", "Cut through the noise"),
        CategorySeed("optimism", "Optimism", "Expect the best"),
        CategorySeed("faith", "Faith", "Trust unseen paths"),
        CategorySeed("renewal", "Renewal", "Begin again boldly"),
        CategorySeed("selflove", "Self Love", "Celebrate you"),
        CategorySeed("intention", "Intention", "Move with meaning"),
        CategorySeed("wisdom", "Wisdom", "Apply timeless truths"),
        CategorySeed("success", "Success", "Define your wins")
    )

    val categories: List<QuoteCategory> = categorySeeds.map {
        QuoteCategory(
            tag = it.tag,
            displayName = it.displayName,
            description = it.description
        )
    }

    private val authors = listOf(
        "Amelia Stone",
        "Noah Rivera",
        "Maya Brooks",
        "Eli Turner",
        "Harper Lane",
        "Lucas Bennett",
        "Zoe Patel",
        "Kai Moreno",
        "Luna Hayes",
        "Rhea Morgan",
        "Nova Ellis",
        "Jude Castillo",
        "Isla Monroe",
        "Rowan Blake",
        "Siena Park",
        "Ezra Collins",
        "Piper Hart",
        "Micah Flynn",
        "Ivy Rhodes",
        "Sage Cameron",
        "Julian West",
        "Quinn Avery",
        "Lena Rivers",
        "Haven Cole",
        "Ari Wilder",
        "Nova James",
        "Remy Calder",
        "Ember Ross",
        "Salem Knox",
        "Aria Vega",
        "Miles Porter",
        "Skye Emerson",
        "Tate Sullivan",
        "Indie Foster",
        "Calla Winters",
        "Reese Dalton",
        "Harlow Pierce",
        "Finley Rhodes",
        "Rory Bennett",
        "Wren Dawson",
        "Ellis Monroe",
        "Emory Blake",
        "Avery Sloan",
        "Keaton Wilde",
        "Juniper Wells",
        "Sia Langford",
        "Koa Madden",
        "Lennon Cruz",
        "Cleo Rivers",
        "Maren Ellis",
        "Dune Carter",
        "Hollis Wren",
        "Elowen Tate",
        "Cypress Hale",
        "Phoenix Reed",
        "Mack Hart",
        "Yara Flynn"
    )

    private val sentenceTemplates = listOf(
        "Give yourself permission to %ACTION% %KEYWORD% with %RITUAL%; %REWARD%.",
        "Let %KEYWORD% lead when you %ACTION% it through %RITUAL% so %REWARD%.",
        "When doubts get loud, %ACTION% %KEYWORD% via %RITUAL% and notice how %REWARD%.",
        "Carve space for %RITUAL%—that's where %KEYWORD% proves %REWARD%.",
        "%RITUAL% may feel small, yet it lets %KEYWORD% ensure %REWARD%.",
        "Say no to one distraction, say yes to %RITUAL%, and let %KEYWORD% promise %REWARD%.",
        "You already carry %KEYWORD%; %ACTION% it with %RITUAL% until %REWARD%.",
        "Turn ordinary minutes into %RITUAL% and watch %KEYWORD% remind you that %REWARD%.",
        "When the day drifts, breathe back into %RITUAL% so %KEYWORD% keeps %REWARD%.",
        "Protect %RITUAL% on your calendar—the moment you do, %KEYWORD% whispers that %REWARD%.",
        "Trade one scroll for %RITUAL%; let %KEYWORD% reframe the day and prove %REWARD%.",
        "Ask a friend to hold you to %RITUAL% so %KEYWORD% keeps building %REWARD%."
    )

    private val actionWords = listOf(
        "water",
        "guard",
        "celebrate",
        "stretch toward",
        "document",
        "practice",
        "listen for",
        "sketch",
        "name",
        "breathe into",
        "honor",
        "protect"
    )

    private val ritualTemplates = listOf(
        "a sunrise note about %KEYWORD%",
        "ten soft breaths repeating %KEYWORD%",
        "a slow walk where you notice %KEYWORD%",
        "writing one line on why %KEYWORD% matters",
        "cleaning your space before welcoming %KEYWORD%",
        "a playlist that mirrors %KEYWORD%",
        "a screen-free tea dedicated to %KEYWORD%",
        "texting someone about their %KEYWORD%",
        "stretching while you visualize %KEYWORD%",
        "lighting a candle that symbolizes %KEYWORD%",
        "a post-it that names today's %KEYWORD%",
        "thirty focused minutes serving %KEYWORD%"
    )

    private val rewardTemplates = listOf(
        "your %CATEGORY% story stays brave",
        "%KEYWORD% keeps your pulse steady",
        "clarity returns to your %CATEGORY%",
        "momentum begins to hum again",
        "the next step feels lighter",
        "gratitude spills into every corner",
        "your voice remembers its strength",
        "others feel safe in your %CATEGORY%",
        "your compass points where it should",
        "energy meets you halfway",
        "confidence starts to stretch",
        "rest finally counts"
    )

    private val keywordBank: Map<String, List<String>> = mapOf(
        "inspiration" to listOf("sparks of wonder", "muse fragments", "wild sketches", "curiosity flares", "lantern ideas", "fresh imagination"),
        "motivation" to listOf("steady momentum", "micro wins", "inner drive", "finish-line focus", "daily grit", "fire within"),
        "mindfulness" to listOf("present breath", "quiet noticing", "gentle pauses", "compassionate awareness", "slow rhythms", "soft focus"),
        "gratitude" to listOf("hidden blessings", "quiet thank-yous", "sunlit favors", "collected kindness", "tiny joys", "everyday miracles"),
        "courage" to listOf("bold heartbeats", "brave openings", "fearless breaths", "undaunted steps", "kind audacity", "steady nerve"),
        "leadership" to listOf("servant vision", "people-first plans", "humble authority", "ethical compass", "listening power", "steady guidance"),
        "productivity" to listOf("deep focus", "intentional sprints", "maker energy", "clean priorities", "purposeful checklists", "flow state"),
        "creativity" to listOf("color storms", "playful drafts", "wild concepts", "maker sparks", "restless imagination", "new palettes"),
        "friendship" to listOf("sacred circles", "shared laughter", "loyal roots", "middle-of-the-night texts", "heart partners", "chosen family"),
        "family" to listOf("home stories", "interwoven roots", "table rituals", "evening hugs", "legacy recipes", "shared histories"),
        "growth" to listOf("stretch seasons", "becoming moments", "quiet evolution", "learning edges", "new rings", "daily upgrades"),
        "spirituality" to listOf("sacred stillness", "whispers of faith", "soulful echoes", "holy margins", "quiet communion", "inner sanctuary"),
        "adventure" to listOf("compass whispers", "wild trails", "passport ink", "open skies", "detours worth taking", "uncharted mornings"),
        "purpose" to listOf("soul assignments", "aligned steps", "why-filled plans", "heart work", "mission sparks", "meaningful maps"),
        "focus" to listOf("calm attention", "single-task truth", "laser clarity", "deep work windows", "mindful traction", "quiet tunnel vision"),
        "wellness" to listOf("slow nourishment", "rested muscles", "hydrated cells", "calm nervous systems", "steady heartbeats", "balanced breathing"),
        "resilience" to listOf("bounce-back grace", "steady spine", "grit with gentleness", "adaptive courage", "unfolding strength", "rooted perseverance"),
        "empathy" to listOf("listening palms", "shared feelings", "soft mirrors", "gentle reflections", "tender attunement", "kind eyes"),
        "patience" to listOf("unhurried trust", "steady timelines", "soft waiting rooms", "calm pacing", "peaceful pauses", "graceful delays"),
        "learning" to listOf("beginner mind", "curious notebooks", "question trails", "study sparks", "aha moments", "growing edges"),
        "balance" to listOf("centered rhythms", "aligned calendars", "stable breath", "calm seasons", "measured pacing", "harmonized hours"),
        "dreams" to listOf("midnight blueprints", "star-lit goals", "vision journals", "future whispers", "wild possibilities", "sleeping plans"),
        "confidence" to listOf("grounded power", "self-trust", "bold presence", "unapologetic voice", "radiant stance", "quiet swagger"),
        "compassion" to listOf("open palms", "tender instincts", "kind courage", "soft boundaries", "gentle advocacy", "healing words"),
        "innovation" to listOf("future sketches", "prototype magic", "inventive leaps", "curiosity labs", "rule-bending ideas", "next-era thinking"),
        "simplicity" to listOf("white space", "clean counters", "quiet closets", "intentional yeses", "purposeful nos", "uncluttered breaths"),
        "determination" to listOf("finish-line fire", "unyielding strides", "disciplined hustle", "stubborn hope", "firm resolve", "drive that stays"),
        "nature" to listOf("forest air", "river sermons", "stone wisdom", "sunlit meadows", "mountain echoes", "desert hush"),
        "humor" to listOf("inside jokes", "belly laughs", "sparkling sarcasm", "playful comebacks", "joyful mischief", "comic relief"),
        "reflection" to listOf("mirror moments", "journal confessions", "midnight honesty", "soul debriefs", "quiet inventory", "gentle audits"),
        "perseverance" to listOf("second winds", "relentless hope", "marathon pace", "unyielding breath", "grit miles", "unyielding heart"),
        "healing" to listOf("soft mending", "restoring light", "gentle rehab", "tissue honesty", "new strength", "care rituals"),
        "kindness" to listOf("unexpected compliments", "door-holding moments", "warm introductions", "handwritten notes", "compassion confetti", "soft gestures"),
        "peace" to listOf("quiet mornings", "unshaken waters", "surrendered breath", "gentle horizons", "undaunted calm", "still hearts"),
        "passion" to listOf("creative blaze", "soul heat", "alive focus", "fire-eyed goals", "magnetic obsession", "alive obsession"),
        "mindset" to listOf("belief rewrites", "thought detox", "perspective pivots", "mental stamina", "curated thoughts", "inner scripts"),
        "potential" to listOf("unopened doors", "sleeping brilliance", "hidden range", "latched gifts", "latent genius", "future strength"),
        "abundance" to listOf("overflowing tables", "enoughness", "wide-open palms", "harvest moments", "plenty mindset", "lavish gratitude"),
        "vision" to listOf("long-view maps", "north-star clarity", "strategic dreams", "scope beyond now", "panoramic sight", "bold foresight"),
        "legacy" to listOf("future storytelling", "impact footprints", "generational notes", "echoing actions", "lasting kindness", "enduring influence"),
        "service" to listOf("lifted neighbors", "helping hands", "sacred volunteering", "community threads", "shared burdens", "humble offerings"),
        "discipline" to listOf("consistent reps", "structured mornings", "aligned calendars", "kept promises", "steady rituals", "practiced focus"),
        "clarity" to listOf("crisp decisions", "fogless plans", "sharpened priorities", "clean knowing", "lucid maps", "polished answers"),
        "optimism" to listOf("bright forecasts", "hopeful pivots", "sunlit viewpoints", "silver-lining scans", "faithful expectations", "cheerful reality"),
        "faith" to listOf("sacred assurance", "holy trust", "unseen anchors", "prayer-soaked steps", "quiet belief", "soul reliance"),
        "renewal" to listOf("fresh pages", "reset rituals", "reblooming seasons", "clean slates", "morning energy", "revived hope"),
        "selflove" to listOf("gentle validations", "mirror kindness", "soft pep talks", "inner applause", "tender boundaries", "compassionate self-talk"),
        "intention" to listOf("purposeful breaths", "aligned yeses", "strategic pauses", "meaningful agendas", "aimed actions", "mindful habits"),
        "wisdom" to listOf("quiet counsel", "earned lessons", "seasoned insight", "time-tested truths", "sage observations", "grounded perspective"),
        "success" to listOf("aligned wins", "values-based milestones", "quiet triumphs", "integrity victories", "fulfilled promises", "sustainable progress")
    )

    private val quotesByCategory: Map<String, List<Quote>> = categories.associate { category ->
        category.tag to generateQuotes(category, QUOTES_PER_CATEGORY)
    }

    fun quotesForCategory(tag: String): List<Quote> =
        quotesByCategory[tag] ?: emptyList()

    private fun generateQuotes(category: QuoteCategory, count: Int): List<Quote> {
        val keywords = keywordBank[category.tag] ?: fallbackKeywords(category)
        return (0 until count).map { index ->
            val template = sentenceTemplates[index % sentenceTemplates.size]
            val keyword = keywords[index % keywords.size]
            val action = actionWords[(index + category.tag.length) % actionWords.size]
            val ritualRaw = ritualTemplates[(index * 3 + category.tag.length) % ritualTemplates.size]
            val rewardRaw = rewardTemplates[(index * 5 + category.tag.length) % rewardTemplates.size]

            val baseTokens = mapOf(
                "%KEYWORD%" to keyword,
                "%CATEGORY%" to category.displayName.lowercase(),
                "%ACTION%" to action
            )
            val ritual = applyTokens(ritualRaw, baseTokens)
            val reward = applyTokens(rewardRaw, baseTokens)

            val content = applyTokens(
                template,
                baseTokens + mapOf(
                    "%RITUAL%" to ritual,
                    "%REWARD%" to reward
                )
            )

            Quote(
                id = "${category.tag}-${index + 1}",
                content = content,
                author = authors[(index * 7 + category.tag.length) % authors.size],
                category = category.displayName
            )
        }
    }

    private fun fallbackKeywords(category: QuoteCategory): List<String> =
        listOf(
            "daily ${category.displayName.lowercase()}",
            "${category.displayName.lowercase()} mantra",
            "${category.displayName.lowercase()} ritual",
            "${category.displayName.lowercase()} compass",
            "${category.displayName.lowercase()} whisper",
            "${category.displayName.lowercase()} reminder"
        )

    private fun applyTokens(text: String, tokens: Map<String, String>): String {
        var sentence = text
        tokens.forEach { (key, value) ->
            sentence = sentence.replace(key, value)
        }
        return sentence.replace("\\s+".toRegex(), " ")
            .replace(" ,", ",")
            .trim()
    }
}

