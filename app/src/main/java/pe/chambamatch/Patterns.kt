package pe.chambamatch

/** Requirement extraction reuses patterns instead of compiling them for every clause. */
private val compiledPatterns = java.util.concurrent.ConcurrentHashMap<Pair<String, RegexOption?>, Regex>()
internal fun cachedRegex(pattern: String, option: RegexOption? = null): Regex = compiledPatterns.getOrPut(pattern to option) {
    if (option == null) Regex(pattern) else Regex(pattern, option)
}
