package app.samedream.nana.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import app.samedream.nana.ui.components.NanaTrioBadge
import app.samedream.nana.ui.theme.NanaButtonStyles
import app.samedream.nana.ui.theme.NanaColors

@Composable
fun RulesDialog(onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier.fillMaxWidth().heightIn(max = 620.dp),
            shape = RoundedCornerShape(18.dp),
            color = NanaColors.PaperSurface,
            border = BorderStroke(2.dp, NanaColors.BorderStrong),
            shadowElevation = 12.dp,
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Nana（七巧记忆）玩法指南",
                        fontSize = 16.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = NanaColors.InkDark,
                        modifier = Modifier.weight(1f),
                    )
                    TextButton(onClick = onDismiss) {
                        Text("关闭", color = NanaColors.Terracotta, fontWeight = FontWeight.Bold)
                    }
                }

                Column(
                    modifier = Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    RuleSection(
                        title = "1. 牌组与发牌（支持 2–6 人）",
                        body = "数字 1~12 每种各 3 张（共 36 张；2 人局移除 11 和 12，共 30 张）。每人手牌自动按「从小到大」排好，其余暗扣在桌面中央。",
                    )
                    RuleSection(
                        title = "2. 轮到你时如何翻牌？（每回合翻满 3 张）",
                        body = "每回合必须完成 3 次翻牌操作，目标是翻出 3 张相同数字凑成「三连」。每次翻牌可二选一：\n" +
                            "• 翻开桌面中央任意一张暗牌；\n" +
                            "• 指定任意一名玩家（包括你自己！），翻开他当前手牌中的「最小牌」或「最大牌」。\n" +
                            "• 同一回合可多次指定同一名玩家（会自动亮出他剩下手牌中的新最小/最大牌）。\n" +
                            "• 即使前两张数字不同，仍需完成第 3 次翻牌（可用于探牌记位）。\n" +
                            "• 3 张翻完后：若全相同则收下三连，否则待全体在线玩家点击「我已看清」确认后再盖回原位、进入下一回合！",
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(NanaColors.GoldSevenBg)
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "3. 三种获胜条件（经典七巧模式）",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = NanaColors.GoldSeven,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            NanaTrioBadge(7, highlighted = true)
                            Text("集齐三张 7 => 立刻绝杀获胜！", fontSize = 12.5.sp, color = NanaColors.InkDark, modifier = Modifier.weight(1f))
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                NanaTrioBadge(2, highlighted = true)
                                Text("+", fontWeight = FontWeight.Bold, color = NanaColors.GoldSeven)
                                NanaTrioBadge(5, highlighted = true)
                                Text("= 7（或 11 - 4 = 7）", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = NanaColors.GoldSeven)
                            }
                            Text("两组和/差为 7 的三连即胜！", fontSize = 12.sp, color = NanaColors.InkDark)
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                NanaTrioBadge(1)
                                NanaTrioBadge(4)
                                NanaTrioBadge(9)
                            }
                            Text("任意 3 组三连即胜（火辣模式除外）", fontSize = 12.sp, color = NanaColors.InkDark)
                        }
                    }

                    RuleSection(
                        title = "4. 三种模式区别",
                        body = "• 经典七巧 (Nana 原版)：三张 7 / 两组和差为 7 / 任意 3 组三连，满足其一即胜。\n" +
                            "• 轻松三连 (Simple)：三张 7 或任意 3 组三连即胜。\n" +
                            "• 火辣七巧 (Spicy)：只能靠三张 7 或两组和差为 7 获胜，普通 3 组不算赢！",
                    )
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    colors = NanaButtonStyles.primary(NanaColors.SageGreen),
                    shape = RoundedCornerShape(10.dp),
                ) {
                    Text("明白了，开始打牌！", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun RuleSection(title: String, body: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = NanaColors.InkDark)
        Text(body, fontSize = 12.5.sp, lineHeight = 18.sp, color = NanaColors.InkMuted)
    }
}
