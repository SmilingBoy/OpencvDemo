package com.shell.cypaytool

import com.shell.gost.util.TimeParser
import com.shell.gost.util.TimeParser2
import org.junit.Before
import org.junit.Test
import java.util.Calendar

class TimeParserTest {
    private lateinit var timeParser: TimeParser
    private val baseCalendar = Calendar.getInstance().apply {
        // 固定基准时间为 2025-08-21 15:32:00
        set(2025, Calendar.AUGUST, 21, 15, 32, 0)
    }

    @Before
    fun setup() {
        // 假设TimeParser已修改为支持注入基准时间（建议添加带Calendar参数的构造函数）
        timeParser = TimeParser()

    }

    // 测试完整日期解析
    @Test
    fun testParseFullDate() {
        val parser = TimeParser2()

        // 测试用例
        val testCases = listOf(
            "记得在 2024 年 5 月 20 日交项目报告",
            "二零二四年五月二十日要去医院复查",
            "今年 5 月 20 日是公司年会",
            "明年 3 月 15 日需要缴纳物业费",
            "去年 12 月 31 日的账单还没付",
            "99 年 12 月 30 日出生的人今天生日",
            "5 月 20 日要给妈妈买礼物",
            "五月二十日有同学聚会",
            "12 月 31 日晚上有跨年活动",
            "本月 10 日提交报销单",
            "上个月 5 日的会议纪要发我一份",
            "下个月最后一天交房租",
            "本周一上午开部门例会",
            "礼拜日去外婆家吃饭",
            "上周三的文件找到了吗",
            "下周五下午 3 点面试",
            "星期 6 去看电影",
            "今天下午四点四十一分提醒我吃饭",
            "明日上午 10 点开会",
            "后天去超市买东西",
            "大后天出差",
            "昨天的快递还没取",
            "前天的会议记录整理一下",
            "3 天后开始放假",
            "两小时后出发去机场",
            "十分钟后提醒我喝水",
            "5 年后换房子",
            "一个月后交论文初稿",
            "两周后考试",
            "凌晨需要抢票",
            "早上 7 点起床",
            "上午处理邮件",
            "中午 12 点吃饭",
            "下午开项目会",
            "傍晚去跑步",
            "晚上十点半睡觉",
            "3 点 40 分开始直播",
            "15:30 参加培训",
            "十点半开会",
            "二十一点一刻下班",
            "十二时零五分出发",
            "零点打卡",
            "31 号交水电费",
            "2 月 29 日计划旅行",
            "24 点前必须完成",
            "0 点 59 分的火车"
        )

        testCases.forEach { text ->
            val result = parser.parse(text)
            println("输入: $text")
            println("输出: $result")
            println()
        }
    }

}