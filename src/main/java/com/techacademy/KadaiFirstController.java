package com.techacademy;

import java.util.Calendar;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class KadaiFirstController {

    @GetMapping("/dayofweek/{date}")
    public String dispDayOfWeek(@PathVariable String date) {

        //String[]parts = date.split("//.");
        int year = Integer.parseInt(date.substring(0,4));
        int month = Integer.parseInt(date.substring(4,6));
        int day = Integer.parseInt(date.substring(6,8));

        Calendar calendar = Calendar.getInstance();
        calendar.set(year,month-1,day);

        int dayofweek = calendar.get(Calendar.DAY_OF_WEEK);
        String[] weekDay = {"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};



        return weekDay[dayofweek - 1];
 }

    @GetMapping("/plus/{val1}/{val2}")
    public int calcPlus(@PathVariable("val1")int val1, @PathVariable("val2")int val2) {
       // int res = 0; 変数宣言
        int res = val1 + val2;
        return res;
    }

    @GetMapping("/minus/{val1}/{val2}")
    public int calcminus(@PathVariable("val1")int val1, @PathVariable("val2")int val2) {
        //int res = 0;
        int res = val1 - val2;
        return res;
    }

    @GetMapping("/times/{val1}/{val2}")
    public int calcTimes(@PathVariable("val1")int val1, @PathVariable("val2")int val2) {
        int res = 0;
        res = val1 * val2;
        return res;
    }

    @GetMapping("/divide/{val1}/{val2}")
    public int calcDivide(@PathVariable("val1")int val1, @PathVariable("val2")int val2) {
        int res = 0;
        res = val1 / val2;
        return res;
    }
}



