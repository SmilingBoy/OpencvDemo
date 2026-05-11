package com.shell.cypaytool

import com.shell.gost.util.TimeParser2
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.util.Calendar

class TimeParserUnitTest {
    private lateinit var timeParser: TimeParser2
    private val baseCalendar = Calendar.getInstance().apply {
        // 固定基准时间为 2024-05-20 10:30:00（周一）
        set(2024, Calendar.MAY, 20, 10, 30, 0)
    }

    @Before
    fun setup() {
        // 假设TimeParser已支持注入基准时间（建议添加带Calendar参数的构造函数）
        timeParser = TimeParser2(baseCalendar)
    }

    // 测试完整日期解析
    @Test
    fun testParseFullDate() {
        val text = "2023年12月31日有重要会议"
        val result = timeParser.parse(text)
        assertEquals("2023-12-31 10:30:00", result)
    }

    // 测试汉字日期解析
    @Test
    fun testParseChineseDate() {
        val text = "二零二四年六月一日儿童节"
        val result = timeParser.parse(text)
        assertEquals("2024-06-01 10:30:00", result)
    }

    // 测试相对年份解析
    @Test
    fun testParseRelativeYear() {
        val text = "去年今日此门中" // 基准年2024，去年为2023
        val result = timeParser.parse(text)
        assertEquals("2023-05-20 10:30:00", result)
    }

    // 测试星期解析（基准日是周一）
    @Test
    fun testParseWeek() {
        val text = "本周五开会" // 基准日5月20日（周一），本周五为5月24日
        val result = timeParser.parse(text)
        assertEquals("2024-05-24 10:30:00", result)
    }

    // 测试今天+具体时间
    @Test
    fun testParseTodayWithTime() {
        val text = "今天下午两点半提交报告"
        val result = timeParser.parse(text)
        assertEquals("2024-05-20 14:30:00", result)
    }

    // 测试明日+时间点
    @Test
    fun testParseTomorrowWithTime() {
        val text = "明天早上六点上课" // 明日为5月21日
        val result = timeParser.parse(text)
        assertEquals("2024-05-21 08:00:00", result)
    }

    // 测试相对时间（分钟后）
    @Test
    fun testParseMinutesAfter() {
        val text = "三十分钟后出发" // 10:30+30分钟=11:00
        val result = timeParser.parse(text)
        assertEquals("2024-05-20 11:00:00", result)
    }

    // 测试时间段+时间点（带"半"）
    @Test
    fun testparseFrameWithHalf() {
        val text = "晚上十点半睡觉"
        val result = timeParser.parse(text)
        assertEquals("2024-05-20 22:30:00", result)
    }

    // 测试汉字时间+刻
    @Test
    fun testParseChineseTimeWithQuarter() {
        val text = "下午三点一刻开会" // 15:15
        val result = timeParser.parse(text)
        assertEquals("2024-05-20 15:15:00", result)
    }

    // 测试24点转次日0点
    @Test
    fun testParse24Point() {
        val text = "今天24点截止提交" // 24点即次日0点
        val result = timeParser.parse(text)
        assertEquals("2024-05-21 00:00:00", result)
    }

    // 测试上个月解析
    @Test
    fun testParseLastMonth() {
        val text = "上个月10号的文件" // 基准月5月，上个月为4月
        val result = timeParser.parse(text)
        assertEquals("2024-04-10 10:30:00", result)
    }

    // 测试两周后解析
    @Test
    fun testParseTwoWeeksAfter() {
        val text = "两周后考试" // 基准日+14天=2024-06-03
        val result = timeParser.parse(text)
        assertEquals("2024-06-03 10:30:00", result)
    }

    // 测试下周几解析（基准日是周一）
    @Test
    fun testParseNextWeekday() {
        val text = "下周二去旅行" // 基准日5月20日（周一），下周二为5月28日
        val result = timeParser.parse(text)
        assertEquals("2024-05-28 10:30:00", result)
    }

    // 测试前天解析
    @Test
    fun testParseTheDayBeforeYesterday() {
        val text = "前天的天气很好" // 基准日5月20日，前天为5月18日
        val result = timeParser.parse(text)
        assertEquals("2024-05-18 10:30:00", result)
    }

    // 测试小时后解析
    @Test
    fun testParseHoursAfter() {
        val text = "5小时后吃晚饭" // 10:30+5小时=15:30
        val result = timeParser.parse(text)
        assertEquals("2024-05-20 15:30:00", result)
    }
}