package com.zero.profile003

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.util.fastForEach
import androidx.compose.ui.util.fastForEachIndexed
import com.zero.profile003.ui.theme.Profile003Theme
import com.zero.profile003.util.px
import com.zero.profile003.util.textPx

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Profile003Theme {

            }
        }
    }
}

val CustomShape = GenericShape { size, _ ->
    val (width, height) = size.width to size.height
    moveTo(width, 0f)
    cubicTo(
        width, width / 2f,
        width / 2, width / 2,
        width / 2, width / 2
    )
    cubicTo(
        0f, width / 2f,
        0f, width,
        0f, width,
    )
    cubicTo(
        0f, width * 3 / 2,
        width / 2f, width * 3 / 2f,
        width / 2f, width * 3 / 2f,
    )
    cubicTo(
        width, width * 3 / 2,
        width, width * 2,
        width, width * 2,
    )
    close()
}

@Preview(showBackground = true)
@Composable
fun ProfileScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Box(
            Modifier
                .align(Alignment.TopEnd)
                .offset(13.px())
                .padding(top = 313.px())
                .size(638.px())
                .clip(CircleShape)
                .background(Color(0xFFFFF6EF))
        )

        Box(
            Modifier
                .align(Alignment.TopStart)
                .offset((-19).px(), (-22).px())
                .size(638.px())
                .clip(CircleShape)
                .background(Color(0xFFFFEFEF))
        )

        Box(
            Modifier
                .fillMaxSize()
                .blur(300.px(), BlurredEdgeTreatment.Unbounded)
                .background(Color.White.copy(0.3f))
        )


        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.White.copy(0.3f),
            topBar = {
                ProfileTopBar()
            },
            bottomBar = {
                ProfileBottomBar()
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                ProfileCard()
                IncomeRow()
                OrderRow()
                GiftCard()
                ToolRow()
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 266.px())
                .width(104.px())
                .height(207.px())
                .clip(CustomShape)
                .background(Color(0xFFFF835C)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.mipmap.icon_cart),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(72.px())
            )
        }
    }

}

@Composable
fun ToolRow() {
    val menus = remember {
        listOf(
            R.mipmap.icon_favorite to "我的收藏",
            R.mipmap.icon_service to "服务专区",
            R.mipmap.icon_history to "历史记录",
            R.mipmap.icon_activity to "活动中心",
            R.mipmap.icon_task to "每周任务",
            R.mipmap.icon_address to "收货地址",
        )
    }
    Column(
        modifier = Modifier
            .padding(horizontal = 60.px())
            .padding(top = 74.px())
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(40.px())
    ) {
        Text(
            text = "常用工具",
            fontWeight = FontWeight.Bold,
            fontSize = 42.textPx(),
            color = Color(0xFF333333)
        )
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(128.px()),
            verticalArrangement = Arrangement.spacedBy(40.px()),
            maxItemsInEachRow = 4
        ) {
            menus.fastForEach { (icon, title) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(
                        painter = painterResource(icon),
                        contentDescription = null,
                        tint = Color(0xFF333333)
                    )
                    Text(
                        text = title,
                        fontSize = 36.textPx(),
                        color = Color(0xFF333333)
                    )
                }
            }
        }
    }
}

@Composable
fun GiftCard() {
    Row(
        modifier = Modifier
            .padding(horizontal = 60.px())
            .padding(top = 74.px())
            .fillMaxWidth()
            .height(200.px())
            .clip(RoundedCornerShape(50.px()))
            .paint(
                painter = painterResource(R.mipmap.gift_card_bg),
                contentScale = ContentScale.FillWidth
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .padding(start = 46.px())
                .fillMaxHeight(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(10.px(), Alignment.CenterVertically)
        ) {
            Text(
                text = buildAnnotatedString {
                    append("签到")
                    withStyle(
                        style = SpanStyle(
                            fontSize = 38.textPx()
                        )
                    ) {
                        append("「领好礼」")
                    }
                },
                fontSize = 36.textPx(),
                fontWeight = FontWeight.Bold,
                color = Color.White,
                maxLines = 1
            )
            Text(
                text = buildAnnotatedString {
                    append("连续签到7天可领取")
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFFAF1F1F),
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append("神秘大礼包")
                    }
                },
                fontSize = 32.textPx(),
                color = Color.White,
                maxLines = 1
            )
        }
        Surface(
            onClick = {},
            modifier = Modifier
                .padding(end = 50.px())
                .width(220.px())
                .height(96.px()),
            contentColor = Color(0xFFFF4242),
            color = Color.White,
            shape = CircleShape
        ) {
            Text(
                text = "立即领取",
                fontWeight = FontWeight.Bold,
                fontSize = 40.textPx(),
                textAlign = TextAlign.Center,
                modifier = Modifier.wrapContentSize()
            )
        }
    }
}

@Composable
fun OrderRow() {
    val menus = remember {
        listOf(
            R.mipmap.icon_pay to "待付款",
            R.mipmap.icon_shipping to "待发货",
            R.mipmap.icon_receive_goods to "待收货",
            R.mipmap.icon_evaluate to "待评价",
            R.mipmap.icon_sale_service to "售后",
        )
    }
    Column(
        modifier = Modifier
            .padding(horizontal = 60.px())
            .padding(top = 74.px())
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(40.px())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "我的订单",
                fontWeight = FontWeight.Bold,
                fontSize = 42.textPx(),
                color = Color(0xFF333333)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.px())
            ) {
                Text(
                    text = "全部订单",
                    fontWeight = FontWeight.Bold,
                    fontSize = 32.textPx(),
                    color = Color(0xFF999999)
                )
                Icon(
                    painter = painterResource(R.mipmap.icon_arrow_right),
                    contentDescription = null,
                    tint = Color(0xFF999999)
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(102.px())
        ) {
            menus.fastForEach { (icon, title) ->
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.px()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(icon),
                        contentDescription = null
                    )

                    Text(
                        text = title,
                        fontSize = 36.textPx(),
                        color = Color(0xFFA4A9AD)
                    )
                }
            }
        }
    }
}

@Composable
fun IncomeRow() {
    Row(
        modifier = Modifier
            .padding(horizontal = 60.px())
            .padding(top = 92.px())
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(60.px())
    ) {
        val cardModifier = Modifier
            .weight(1f)
//            新IDE创建项目没有加入foundation依赖
            .dropShadow(
                shape = RoundedCornerShape(50.px()),
                shadow = Shadow(
                    radius = 40.px(),
                    spread = 10.px(),
                    color = Color(0xFFFFF2F2),
                    offset = DpOffset(10.px(), 20.px())
                )
            )
            .clip(RoundedCornerShape(50.px()))
            .background(Color.White)
            .padding(horizontal = 41.px(), vertical = 63.px())
        IncomeCard(
            modifier = cardModifier,
            icon = R.mipmap.icon_income,
            title = "128.36",
            label = "累计收益(元)"
        )
        IncomeCard(
            modifier = cardModifier,
            icon = R.mipmap.icon_balance,
            title = "105.06",
            label = "账户余额(元)"
        )
    }
}

@Composable
fun IncomeCard(
    modifier: Modifier = Modifier,
    icon: Int,
    title: String,
    label: String
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(52.px())
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(84.px())
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(28.px())
        ) {
            Text(
                text = title,
                fontSize = 62.textPx(),
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333),
                maxLines = 1
            )
            Text(
                text = title,
                fontSize = 40.textPx(),
                fontWeight = FontWeight.Normal,
                color = Color(0xFFB59F9D),
                maxLines = 1
            )
        }
    }

}

@Composable
fun ProfileCard() {
    val strokeWidth = 6.px()
    Row(
        modifier = Modifier
            .padding(horizontal = 60.px())
            .padding(top = 64.px())
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(R.mipmap.user_avatar),
            contentDescription = null,
            modifier = Modifier
                .size(200.px())
                .clip(CircleShape)
                .drawWithContent {
                    drawContent()
                    drawCircle(
                        color = Color.White,
                        radius = size.minDimension / 2f - strokeWidth.toPx() / 2f,
                        style = Stroke(strokeWidth.toPx())
                    )
                }
        )

        Column(
            modifier = Modifier
                .padding(start = 40.px())
                .weight(1f)
        ) {
            Text(
                text = "蒸汽火车的茄子",
                fontWeight = FontWeight.Bold,
                fontSize = 52.textPx(),
                color = Color(0xFF333333)
            )
            Spacer(Modifier.height(20.px()))
            Text(
                text = buildAnnotatedString {
                    append("成长值")
                    append(" ")
                    withStyle(
                        style = SpanStyle(
                            fontSize = 20.textPx(),
                            color = Color(0xFFFF4242)
                        )
                    ) {
                        append("85/120")
                    }
                },
                fontSize = 36.textPx(),
                color = Color(0xFFB59F9D)
            )
            Spacer(Modifier.height(16.px()))
            Box(
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    Modifier
                        .height(10.px())
                        .width(390.px())
                        .clip(CircleShape)
                        .background(Color.White)
                )
                Box(
                    Modifier
                        .height(10.px())
                        .width(171.px())
                        .clip(CircleShape)
                        .background(
                            brush = Brush.horizontalGradient(
                                0.96f to Color(0xFFFF4242),
                                1f to Color(0xFFFFC2C2),
                            )
                        )
                )
                Box(
                    Modifier
                        .offset(160.px())
                        .size(12.px())
                        .clip(CircleShape)
                        .blur(10.px(), BlurredEdgeTreatment.Unbounded)
                        .background(Color(0xFFFF4242))
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.px())
        ) {
            Text(
                text = "编辑资料",
                fontSize = 32.textPx(),
                color = Color(0xFFB59F9D)
            )
            Image(
                painter = painterResource(R.mipmap.icon_arrow_right),
                contentDescription = null,
                modifier = Modifier.size(32.px())
            )
        }
    }
}

@Composable
fun ProfileBottomBar() {
    val navs = remember {
        listOf(
            R.mipmap.nav_home to "首页",
            R.mipmap.nav_message to "消息",
            R.mipmap.nav_profile to "我的",
        )
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.px())
            .background(Color.White)
            .navigationBarsPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        navs.fastForEachIndexed { index, item ->
            NavItem(
                modifier = Modifier.width(144.px()),
                icon = item.first,
                label = item.second,
                selected = index == (navs.size - 1)
            )
        }
    }
}

@Composable
fun NavItem(
    modifier: Modifier = Modifier,
    icon: Int,
    label: String,
    selected: Boolean
) {
    val animatedColor by animateColorAsState(
        targetValue = if (selected) Color(0xFFFF4242) else Color(0xFF8D93A5)
    )
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.px())
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(82.px())
        )
        Text(
            text = label,
            fontWeight = FontWeight.Normal,
            fontSize = 40.textPx(),
            color = animatedColor
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileTopBar() {
    TopAppBar(
        title = {},
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent
        ),
        actions = {
            IconButton(onClick = {}) {
                Image(
                    painter = painterResource(R.mipmap.icon_setting),
                    contentDescription = null
                )
            }
            Spacer(Modifier.width(96.px()))
            IconButton(onClick = {}) {
                Image(
                    painter = painterResource(R.mipmap.icon_scan),
                    contentDescription = null
                )
            }
            Spacer(Modifier.width(72.px()))
        }
    )
}