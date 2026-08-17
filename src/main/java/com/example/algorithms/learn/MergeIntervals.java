package com.example.algorithms.learn;

import java.util.ArrayList;
import java.util.List;
// Given a collection of intervals, merge all overlapping intervals.

// For example,
// Given [1,3],[2,6],[8,10],[15,18],
// return [1,6],[8,10],[15,18].
public class MergeIntervals {
    /**
     * Definition for an interval.
     */

    public static class Interval {
        int start;
        int end;

        Interval() {
            start = 0;
            end = 0;
        }

        Interval(int s, int e) {
            start = s;
            end = e;
        }
    }

    public List<Interval> merge(List<Interval> intervals) {
        // null = "chưa có interval nào đang gom", thay cho sentinel start==0 && end==0
        // (dùng 0 làm cờ sẽ hiểu sai interval hợp lệ như [0,2])
        Interval tempInterval = null;
        int i = 0;
        while (i < intervals.size()) {
            if (tempInterval == null) {
                tempInterval = new Interval(intervals.get(i).start, intervals.get(i).end);
                intervals.remove(i);
                if (i >= intervals.size()) {
                    break; // vừa remove phần tử cuối, không còn gì để so sánh
                }
            }

            if (tempInterval.end >= intervals.get(i).start) {
                // Math.max: interval lồng nhau như [1,10] + [2,3] phải giữ end = 10
                tempInterval.end = Math.max(tempInterval.end, intervals.get(i).end);
                intervals.remove(i);
            } else {
                intervals.add(i, tempInterval);
                // rebind sang object MỚI: nếu mutate tempInterval ở đây thì
                // intervals.get(i) (cùng reference) cũng bị đổi theo
                tempInterval = new Interval(intervals.get(i + 1).start, intervals.get(i + 1).end);
                i++;
            }
        }

        // interval cuối vẫn còn trong tempInterval, chưa được add:
        // nhánh else ở trên chỉ chạy khi có interval phía sau không overlap,
        // interval cuối cùng thì không có ai đứng sau nó
        if (tempInterval != null) {
            intervals.add(tempInterval);
        }

        return intervals;
    }

    public static void main(String[] args) {
        List<Interval> intervals = new ArrayList<Interval>();
        intervals.add(new Interval(1, 3));
        intervals.add(new Interval(2, 6));
        intervals.add(new Interval(7, 10));
        intervals.add(new Interval(11, 13));
        MergeIntervals solution = new MergeIntervals();
        List<Interval> rIntervals = solution.merge(intervals);

        for (Interval interval : rIntervals) {
            System.out.println(interval.start + " " + interval.end);
        }
    }
}
