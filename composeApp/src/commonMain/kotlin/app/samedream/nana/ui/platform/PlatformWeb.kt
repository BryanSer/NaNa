package app.samedream.nana.ui.platform

expect fun defaultServerBaseUrl(): String
expect fun buildInviteUrl(roomCode: String): String
expect fun buildAgentInviteUrl(roomCode: String): String
expect fun buildAgentGuideUrl(): String
expect fun copyTextToClipboard(text: String)
expect fun openExternalUrl(url: String)
expect fun saveLocalStorage(key: String, value: String)
expect fun loadLocalStorage(key: String): String?
expect fun removeLocalStorage(key: String)
expect fun setUrlHash(hash: String)
