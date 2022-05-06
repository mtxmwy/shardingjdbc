/**
 * Copyright 2018 人人开源 http://www.renren.io
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */

package com.mt.demo.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import org.apache.commons.lang3.StringUtils;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import sun.applet.Main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 日期处理
 *
 * @author chenshun
 * @email sunlightcs@gmail.com
 * @date 2016年12月21日 下午12:53:33
 */
public class DateUtils {
    /**
     * 时间格式(yyyy-MM-dd)
     */
    public final static String DATE_PATTERN = "yyyy-MM-dd";
    /**
     * 时间格式(yyyy-MM)
     */
    public final static String MONTH_PATTERN = "yyyy-MM";
    /**
     * 时间格式(yyyy-MM-dd HH:mm:ss)
     */
    public final static String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    /**
     * 时间格式(yyyyMMdd)
     */
    public final static String DATE_PATTERN_YYYYMMDD = "yyyyMMdd";
    /**
     * 时间格式(yyyyMMddHHmmss)
     */
    public final static String DATE_PATTERN_YYYYMMDDHHMMSS = "yyyyMMddHHmmss";

    private static final SimpleDateFormat yearJoinMonthFormat = new SimpleDateFormat("yyyyMM");

    private static final SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");

    public static SimpleDateFormat format = new SimpleDateFormat(DATE_TIME_PATTERN);

    /**
     * 默认过期时长，单位：秒
     */
    public final static long DEFAULT_EXPIRE = 60 * 60 * 24;

    /**
     * 日期格式化 日期格式为：yyyy-MM-dd
     *
     * @param date 日期
     * @return 返回yyyy-MM-dd格式日期
     */
    public static String format(Date date) {
        return format(date, DATE_PATTERN);
    }

    /**
     * 日期格式化 日期格式为：yyyy-MM-dd
     *
     * @param date    日期
     * @param pattern 格式，如：DateUtils.DATE_TIME_PATTERN
     * @return 返回yyyy-MM-dd格式日期
     */
    public static String format(Date date, String pattern) {
        if (date != null) {
            SimpleDateFormat df = new SimpleDateFormat(pattern);
            return df.format(date);
        }
        return null;
    }

    /**
     * 字符串转换成日期
     *
     * @param strDate 日期字符串
     * @param pattern 日期的格式，如：DateUtils.DATE_TIME_PATTERN
     */
    public static Date stringToDate(String strDate, String pattern) {
        if (StrUtil.isBlank(strDate)) {
            return null;
        }

        DateTimeFormatter fmt = DateTimeFormat.forPattern(pattern);
        return fmt.parseLocalDateTime(strDate).toDate();
    }


    public static String dateTimeToStr(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_PATTERN);
        return sdf.format(date);
    }

    public static String dateToStr(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
        return sdf.format(date);
    }

    public static String dateToStryyyy(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy");
        return sdf.format(date);
    }

    /**
     * 自适应转换日期
     *
     * @param strDate
     * @return
     * @throws ParseException
     */
    public static Date stringToDateAdaption(String strDate) throws ParseException {
        if (strDate == null) {
            throw new IllegalArgumentException("Date and Patterns must not be null");
        }
        try {
            if (strDate.contains("-")) {
                if (strDate.contains(":")) {
                    return stringToDate(strDate, DATE_TIME_PATTERN);
                } if (strDate.lastIndexOf("-") == 4) {
                    return stringToDate(strDate, MONTH_PATTERN);
                }
                else {
                    return stringToDate(strDate, DATE_PATTERN);
                }
            } else if (strDate.matches("^\\d+$")) {
                Long lDate = Long.parseLong(strDate);
                return new Date(lDate);
            } else if (strDate.matches("^[A-Z].*$")){
                SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.US);
                return sdf.parse(strDate);
            }else {
                return stringToDate(strDate, DATE_PATTERN_YYYYMMDD);
            }
        } catch (Exception e) {
            throw new ParseException("Unable to parse the date: " + strDate, -1);
        }
    }

    /**
     * 根据周数，获取开始日期、结束日期
     *
     * @param week 周期  0本周，-1上周，-2上上周，1下周，2下下周
     * @return 返回date[0]开始日期、date[1]结束日期
     */
    public static Date[] getWeekStartAndEnd(int week) {
        DateTime dateTime = new DateTime();
        LocalDate date = new LocalDate(dateTime.plusWeeks(week));

        date = date.dayOfWeek().withMinimumValue();
        Date beginDate = date.toDate();
        Date endDate = date.plusDays(6).toDate();
        return new Date[]{beginDate, endDate};
    }

    /**
     * 对日期的【秒】进行加/减
     *
     * @param date    日期
     * @param seconds 秒数，负数为减
     * @return 加/减几秒后的日期
     */
    public static Date addDateSeconds(Date date, int seconds) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusSeconds(seconds).toDate();
    }

    /**
     * 对日期的【分钟】进行加/减
     *
     * @param date    日期
     * @param minutes 分钟数，负数为减
     * @return 加/减几分钟后的日期
     */
    public static Date addDateMinutes(Date date, int minutes) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusMinutes(minutes).toDate();
    }

    /**
     * 对日期的【小时】进行加/减
     *
     * @param date  日期
     * @param hours 小时数，负数为减
     * @return 加/减几小时后的日期
     */
    public static Date addDateHours(Date date, int hours) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusHours(hours).toDate();
    }

    /**
     * 对日期的【天】进行加/减
     *
     * @param date 日期
     * @param days 天数，负数为减
     * @return 加/减几天后的日期
     */
    public static Date addDateDays(Date date, int days) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusDays(days).toDate();
    }

    /**
     * 计算截止日期加1
     *
     * @param date
     * @return
     */
    public static String addOneDayWithObj(String date) {
        if (date == null) {
            throw new IllegalArgumentException("Date and Patterns must not be null");
        }
        Date date1 = stringToDate(date, DATE_PATTERN);
        return format(addDateDays(date1, 1));
    }

    /**
     * 对日期的【周】进行加/减
     *
     * @param date  日期
     * @param weeks 周数，负数为减
     * @return 加/减几周后的日期
     */
    public static Date addDateWeeks(Date date, int weeks) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusWeeks(weeks).toDate();
    }

    /**
     * 对日期的【月】进行加/减
     *
     * @param date   日期
     * @param months 月数，负数为减
     * @return 加/减几月后的日期
     */
    public static Date addDateMonths(Date date, int months) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusMonths(months).toDate();
    }

    /**
     * 对日期的【年】进行加/减
     *
     * @param date  日期
     * @param years 年数，负数为减
     * @return 加/减几年后的日期
     */
    public static Date addDateYears(Date date, int years) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusYears(years).toDate();
    }

    public static boolean isFutureDate(String date) {
        Date future = stringToDate(date, DATE_PATTERN);
        return future.after(DateUtil.yesterday());
    }

    public static boolean isFutureTime(String date) {
        Date future = stringToDate(date, DATE_TIME_PATTERN);
        return future.after(new Date());
    }

    public static boolean isFutureTime(Date date) {
        return date.after(DateUtil.yesterday());
    }

    /**
     * 获取传入日期所在年的第一天
     *
     * @param date
     * @return
     */
    public static Date getFirstDayDateOfYear(final Date date) {
        String year = format(date, "yyyy");
        final Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(Calendar.YEAR, Integer.parseInt(year));
        return cal.getTime();
    }

    /**
     * 获取传入日期所在月份第一天
     *
     * @param date
     * @return
     */
    public static String getFirstDayOfMonth(final Date date) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.MONTH, 0);
        c.set(Calendar.DAY_OF_MONTH, 1);//设置为1号,当前日期既为本月第一天

        return format(c.getTime());
    }

    /**
     * 获取传入日期所在的月份
     *
     * @param date
     * @return
     */
    public static int getMonthOfDate(final Date date) {
        String month = format(date, "MM");
        return Integer.parseInt(month);
    }

    /**
     * 今天还剩多少秒
     *
     * @return
     */
    public static Long getTodayLastSeconds() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String nowStr = dateFormat.format(new Date());
        String endStr = nowStr.substring(0, nowStr.indexOf(" ")) + " 23:59:59";
        try {
            return (dateFormat.parse(endStr).getTime() - dateFormat.parse(nowStr).getTime()) / 1000;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0L;
    }

    /**
     * 获取今天以后的日期
     *
     * @return
     */
    public static Date getDateAfter(Date d, int day) {
        Calendar now = Calendar.getInstance();
        now.setTime(d);
        now.set(Calendar.DATE, now.get(Calendar.DATE) + day);
        return now.getTime();
    }


    /**
     * 获取今天之前的日期
     *
     * @return
     */
    public static Date getDateBefore(Date d, int day) {
        Calendar now = Calendar.getInstance();
        now.setTime(d);
        now.set(Calendar.DATE, now.get(Calendar.DATE) - day);
        return now.getTime();
    }

    /**
     * 获取今天以后的日期
     *
     * @return
     */
    public static String getDateAfterStr(Date d, int day) {
        return dateTimeToStr(getDateAfter(d, day));
    }


    public static String getLastDayByYYYYmm(String date){

        Date dateTime = getYYYYmmdd(date);
        if (null == dateTime) {
            return null;
        }
        String day_last = null;
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        //创建日历
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateTime);
        calendar.add(Calendar.MONTH, 1);  //加一个月
        calendar.set(Calendar.DATE, 1);  //设置为该月第一天
        calendar.add(Calendar.DATE, -1);  //再减一天即为上个月最后一天
        day_last = format.format(calendar.getTime())+" 23:59:59";
        return day_last;
    }

    public static String getFirstDayByYYYYmm(String date) {
        Date dateTime = getYYYYmmdd(date);
        if (null == dateTime) {
            return null;
        }
        String day_first = null;
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

        //创建日历
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateTime);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        day_first = format.format(calendar.getTime())+" 00:00:00";
        return day_first;
    }

    private static Date getYYYYmmdd(String date){
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String datePattern = "\\d{4}-\\d{2}-\\d{2}";
        Matcher match = Pattern.compile(datePattern).matcher(date);
        try {
            if(match.matches()){
                return format.parse(date);
            }
            return format.parse(date.concat("-01"));

        }catch (Exception e){
            e.fillInStackTrace();
        }
        return null;
    }

    /**
     * @Description: 查看两段时间是否有交集
     * @Author:      mutong
     * @CreateDate:  2021/4/21 16:19
     * @UpdateUser:  mutong
     * @UpdateDate:  2021/4/21 16:19
     */
    public static boolean isOverlap(String startdate1, String enddate1,String startdate2, String enddate2) {
        Date leftStartDate = null;
        Date leftEndDate = null;
        Date rightStartDate = null;
        Date rightEndDate = null;
        try {
            leftStartDate = format.parse(startdate1);
            leftEndDate = format.parse(enddate1);
            rightStartDate = format.parse(startdate2);
            rightEndDate = format.parse(enddate2);
        } catch (ParseException e) {
            return false;
        }

        return
                ((leftStartDate.getTime() >= rightStartDate.getTime())
                        && leftStartDate.getTime() < rightEndDate.getTime())
                        ||
                        ((leftStartDate.getTime() > rightStartDate.getTime())
                                && leftStartDate.getTime() <= rightEndDate.getTime())
                        ||
                        ((rightStartDate.getTime() >= leftStartDate.getTime())
                                && rightStartDate.getTime() < leftEndDate.getTime())
                        ||
                        ((rightStartDate.getTime() > leftStartDate.getTime())
                                && rightStartDate.getTime() <= leftEndDate.getTime());

    }

    public static String getYearJoinMonthByMillisecond(long millisecond) {

        return yearJoinMonthFormat.format(new Date(millisecond));
    }


    public static String getYearByMillisecond(long millisecond) {

        return yearFormat.format(new Date(millisecond));
    }


    public static void main(String[] args) {
//        System.out.println(getLastDayByYYYYmm("2021-01"));
//        System.out.println(getFirstDayByYYYYmm("2021-01"));
//
//        System.out.println(getLastDayByYYYYmm("2020-12"));
//        System.out.println(getFirstDayByYYYYmm("2020-12"));
//
//        System.out.println(getLastDayByYYYYmm("2020-06-05"));
//        System.out.println(getFirstDayByYYYYmm("2019-08-28"));

        System.out.println(isOverlap("2021-04-21 00:00:00","2021-04-21 23:59:59","2021-04-17 00:00:00","2021-04-21 " +
                "04:59:59"));
    }

}
