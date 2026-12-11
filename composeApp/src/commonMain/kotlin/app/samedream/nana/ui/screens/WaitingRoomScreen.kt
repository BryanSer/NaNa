package app.samedream.nana.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.samedream.nana.core.engine.NanaRules
import app.samedream.nana.core.model.GameMode
import app.samedream.nana.core.model.ProjectedNanaView
import app.samedream.nana.ui.platform.buildAgentInviteUrl
import app.samedream.nana.ui.platform.buildInviteUrl
import app.samedream.nana.ui.platform.copyTextToClipboard
import app.samedream.nana.ui.theme.NanaButtonStyles
import app.samedream.nana.ui.theme.NanaColors

@Composable
fun WaitingRoomScreen(
    view: ProjectedNanaView,
    myPlayerId: String,
    errorBanner: String?,
    infoBanner: String?,
    onToggleReady: (Boolean) -> Unit,
    onUpdateSettings: (GameMode, Boolean) -> Unit,
    onAddBot: () -> Unit,
    onRemoveBot: (String) -> Unit,
    onStartGame: () -> Unit,
    onLeave: () -> Unit,
    onCopiedInvite: (String) -> Unit,
    onShowRules: () -> Unit,
) {
    val isHost = view.hostPlayerId == myPlayerId
    val me = view.players.firstOrNull { it.playerId == myPlayerId }
    val inviteUrl = remember(view.roomCode) { buildInviteUrl(view.roomCode) }
    val agentInviteUrl = remember(view.roomCode) { buildAgentInviteUrl(view.roomCode) }
    val allHumansReady = view.players.all { it.playerId == view.hostPlayerId || it.isBot || it.isReady }
    val canStart = isHost && view.players.size in NanaRules.MIN_PLAYERS..NanaRules.MAX_PLAYERS && allHumansReady

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NanaColors.WashiBg)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = "Nana · 联机准备厅",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = NanaColors.InkDark,
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = NanaColors.GoldSevenBg,
                        border = BorderStroke(1.5.dp, NanaColors.GoldSeven),
                    ) {
                        Text(
                            text = "房间 ${view.roomCode}",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            color = NanaColors.GoldSeven,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp,
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onShowRules,
                        colors = NanaButtonStyles.secondary(),
                        border = NanaButtonStyles.secondaryBorder(),
                        shape = RoundedCornerShape(10.dp),
                    ) {
                        Text("玩法说明", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onLeave,
                        colors = NanaButtonStyles.secondary(),
                        border = NanaButtonStyles.secondaryBorder(),
                        shape = RoundedCornerShape(10.dp),
                    ) {
                        Text("离开房间", fontSize = 13.sp, color = NanaColors.AlertRed, fontWeight = FontWeight.Bold)
                    }
                }
            }

            if (errorBanner != null) {
                BannerStrip(text = errorBanner, isError = true)
            } else if (infoBanner != null) {
                BannerStrip(text = infoBanner, isError = false)
            }

            // Invite links card (Human + AI Agent)
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = NanaColors.PaperSurface,
                border = BorderStroke(1.5.dp, NanaColors.BorderWarm),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("邀请人类好友加入（免注册）", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = NanaColors.InkDark)
                            Text(inviteUrl, fontSize = 12.sp, color = NanaColors.CobaltBlue)
                        }
                        Spacer(Modifier.width(12.dp))
                        Button(
                            onClick = {
                                copyTextToClipboard(inviteUrl)
                                onCopiedInvite("已复制好友邀请链接：$inviteUrl")
                            },
                            colors = NanaButtonStyles.primary(NanaColors.CobaltBlue),
                            shape = RoundedCornerShape(10.dp),
                        ) {
                            Text("复制好友链接", fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                        }
                    }

                    HorizontalDivider(color = NanaColors.TableMatBorder)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("🤖 邀请外部 AI Agent 参战（含完整玩法与 REST 接口）", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = NanaColors.SageGreen)
                            Text(agentInviteUrl, fontSize = 12.sp, color = NanaColors.SageGreen)
                        }
                        Spacer(Modifier.width(12.dp))
                        Button(
                            onClick = {
                                copyTextToClipboard(agentInviteUrl)
                                onCopiedInvite("已复制 Agent 邀请链接（可直接发给任意 AI Agent）：$agentInviteUrl")
                            },
                            colors = NanaButtonStyles.primary(NanaColors.SageGreen),
                            shape = RoundedCornerShape(10.dp),
                        ) {
                            Text("复制 Agent 链接", fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                        }
                    }
                }
            }

            // Players list
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = NanaColors.PaperSurface,
                border = BorderStroke(1.5.dp, NanaColors.BorderWarm),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        val dealHint = if (view.players.size in 2..6) {
                            val lay = NanaRules.layoutForPlayerCount(view.players.size)
                            "当前发牌：1~${lay.maxCardValue} · 每人 ${lay.handSize} 张 + 桌面 ${lay.centerSize} 张"
                        } else {
                            "至少需要 2 名玩家（最多 6 人）"
                        }
                        Column {
                            Text(
                                text = "已落座玩家 (${view.players.size}/${NanaRules.MAX_PLAYERS})",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = NanaColors.InkDark,
                            )
                            Text(dealHint, fontSize = 12.sp, color = NanaColors.InkMuted)
                        }
                        if (isHost && view.players.size < NanaRules.MAX_PLAYERS) {
                            OutlinedButton(
                                onClick = onAddBot,
                                colors = NanaButtonStyles.secondary(),
                                border = NanaButtonStyles.secondaryBorder(),
                                shape = RoundedCornerShape(10.dp),
                            ) {
                                Text("+ 添加 AI 牌友", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NanaColors.SageGreen)
                            }
                        }
                    }

                    view.players.forEach { p ->
                        val isMe = p.playerId == myPlayerId
                        val pIsHost = p.playerId == view.hostPlayerId
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isMe) NanaColors.GoldSevenBg.copy(alpha = 0.55f) else NanaColors.PaperSoft)
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(if (p.isConnected) NanaColors.SageGreen else NanaColors.InkLight)
                                )
                                Text(
                                    text = "${p.seatIndex + 1}号 · ${p.nickname}${if (isMe) " (你)" else ""}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NanaColors.InkDark,
                                )
                                if (pIsHost) {
                                    TagChip("房主", NanaColors.Terracotta, Color.White)
                                }
                                if (p.isBot) {
                                    TagChip("AI", NanaColors.CobaltBlue, Color.White)
                                }
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                if (pIsHost || p.isBot || p.isReady) {
                                    TagChip("已准备", NanaColors.SageBg, NanaColors.SageGreen)
                                } else {
                                    TagChip("等待准备", NanaColors.DisabledSurface, NanaColors.InkMuted)
                                }
                                if (isHost && p.isBot) {
                                    TextButton(
                                        onClick = { onRemoveBot(p.playerId) },
                                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp),
                                    ) {
                                        Text("移除", color = NanaColors.AlertRed, fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Rules / Mode settings
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = NanaColors.PaperSurface,
                border = BorderStroke(1.5.dp, NanaColors.BorderWarm),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = if (isHost) "对局规则设置（房主可调）" else "当前对局规则",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = NanaColors.InkDark,
                    )
                    GameMode.entries.forEach { mode ->
                        val selected = view.mode == mode
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .then(
                                    if (isHost) Modifier.clickable { onUpdateSettings(mode, view.extraTurnOnTrio) }
                                    else Modifier
                                ),
                            shape = RoundedCornerShape(10.dp),
                            color = if (selected) NanaColors.GoldSevenBg else NanaColors.PaperSoft,
                            border = BorderStroke(
                                width = if (selected) 2.dp else 1.dp,
                                color = if (selected) NanaColors.GoldSeven else NanaColors.BorderWarm,
                            ),
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = mode.titleZh,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selected) NanaColors.GoldSeven else NanaColors.InkDark,
                                )
                                Text(mode.descriptionZh, fontSize = 12.sp, color = NanaColors.InkMuted)
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("连击奖励（凑成三连再走一回合）", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = NanaColors.InkDark)
                            Text("默认关闭以贴合日版 Nana 原版节奏", fontSize = 11.5.sp, color = NanaColors.InkMuted)
                        }
                        Switch(
                            checked = view.extraTurnOnTrio,
                            enabled = isHost,
                            onCheckedChange = { checked -> onUpdateSettings(view.mode, checked) },
                        )
                    }
                }
            }

            // Action footer
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (isHost) {
                    Button(
                        onClick = onStartGame,
                        enabled = canStart,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = NanaButtonStyles.primary(NanaColors.Terracotta),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        val label = when {
                            view.players.size < NanaRules.MIN_PLAYERS -> "至少需要 2 名玩家（可邀请好友或点上方添加 AI）"
                            !allHumansReady -> "等待其他玩家点击「准备」..."
                            else -> "开始洗牌发牌！（${view.players.size} 人局）"
                        }
                        Text(label, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
                    }
                } else if (me != null) {
                    Button(
                        onClick = { onToggleReady(!me.isReady) },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = NanaButtonStyles.primary(
                            if (me.isReady) NanaColors.InkMuted else NanaColors.SageGreen
                        ),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Text(
                            text = if (me.isReady) "已准备（点击取消准备）" else "点击准备，等待房主开局",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                        )
                    }
                }
            }

            OpenSourceFooter(compact = true, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
internal fun BannerStrip(text: String, isError: Boolean) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = if (isError) NanaColors.AlertRedBg else NanaColors.SageBg,
        border = BorderStroke(1.dp, if (isError) NanaColors.AlertRed else NanaColors.SageGreen),
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            color = if (isError) NanaColors.AlertRed else NanaColors.SageGreen,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
internal fun TagChip(text: String, bg: Color, fg: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bg)
            .padding(horizontal = 7.dp, vertical = 2.dp)
    ) {
        Text(text = text, color = fg, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}
