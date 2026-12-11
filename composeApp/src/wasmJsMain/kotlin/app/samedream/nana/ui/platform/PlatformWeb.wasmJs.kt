package app.samedream.nana.ui.platform

import kotlinx.browser.window

actual fun defaultServerBaseUrl(): String {
    val origin = window.location.origin
    return if (origin.startsWith("http://") || origin.startsWith("https://")) origin else "https://nana.samedream.app"
}

actual fun buildInviteUrl(roomCode: String): String {
    val origin = defaultServerBaseUrl().trimEnd('/')
    return "$origin/#/join/${roomCode.trim().uppercase()}"
}

actual fun buildAgentInviteUrl(roomCode: String): String {
    val origin = defaultServerBaseUrl().trimEnd('/')
    return "$origin/agent/join/${roomCode.trim().uppercase()}"
}

actual fun buildAgentGuideUrl(): String {
    val origin = defaultServerBaseUrl().trimEnd('/')
    return "$origin/agent"
}

private fun jsCopyToClipboard(text: String): Unit = js(
    "(navigator.clipboard && navigator.clipboard.writeText ? navigator.clipboard.writeText(text).catch(function(){}) : undefined)"
)

actual fun copyTextToClipboard(text: String) {
    runCatching { jsCopyToClipboard(text) }
}

private fun jsOpenExternalUrl(url: String): Unit = js(
    "(window.open ? window.open(url, '_blank', 'noopener,noreferrer') : undefined)"
)

actual fun openExternalUrl(url: String) {
    runCatching { jsOpenExternalUrl(url) }
}

private fun jsSetLocalStorage(key: String, value: String): Unit = js(
    "(window.localStorage ? window.localStorage.setItem(key, value) : undefined)"
)

private fun jsGetLocalStorage(key: String): String? = js(
    "(window.localStorage ? window.localStorage.getItem(key) : null)"
)

private fun jsRemoveLocalStorage(key: String): Unit = js(
    "(window.localStorage ? window.localStorage.removeItem(key) : undefined)"
)

private fun jsSetHash(hash: String): Unit = js(
    "(window.history && window.history.replaceState ? window.history.replaceState(null, '', hash || window.location.pathname) : (window.location.hash = hash))"
)

actual fun saveLocalStorage(key: String, value: String) {
    runCatching { jsSetLocalStorage(key, value) }
}

actual fun loadLocalStorage(key: String): String? =
    runCatching { jsGetLocalStorage(key) }.getOrNull()

actual fun removeLocalStorage(key: String) {
    runCatching { jsRemoveLocalStorage(key) }
}

actual fun setUrlHash(hash: String) {
    runCatching { jsSetHash(hash) }
}
