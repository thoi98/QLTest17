package com.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

public class StringDiff implements Comparable<StringDiff> {
    private int count;

    @Getter
    private final Stack<int[]> groupsOld = new Stack<>();

    @Getter
    private final Stack<int[]> groupsNew = new Stack<>();

    private StringDiff() {
    }

    private StringDiff(StringDiff stringDiff) {
        this.count = stringDiff.count;
        this.groupsOld.addAll(stringDiff.groupsOld);
        this.groupsNew.addAll(stringDiff.groupsNew);
    }

    private void incrementCount() {
        ++count;
    }

    private int getTotalGroups() {
        return groupsOld.size() + groupsNew.size();
    }

    @Override
    public int compareTo(@NotNull StringDiff stringDiff) {
        int countCompare = Integer.compare(this.count, stringDiff.count);
        if (countCompare != 0) {
            return countCompare;
        }
        int groupCountCompare = Integer.compare(stringDiff.getTotalGroups(), this.getTotalGroups());
        if (groupCountCompare != 0) {
            return groupCountCompare;
        }
        return Integer.compare(stringDiff.groupsNew.size(), this.groupsNew.size());
    }

    public static Result getDiff(String oldString, String newString) {
        int m = oldString.length();
        int n = newString.length();

        StringDiff[][] memo = new StringDiff[m][n];
        BiFunction<Integer, Integer, StringDiff> getNext = (i, j) -> {
            if (i >= m || j >= n) {
                return new StringDiff();
            }
            return memo[i][j];
        };

        for (int i = m - 1; i >= 0; --i) {
            for (int j = n - 1; j >= 0; --j) {
                List<StringDiff> next = new ArrayList<>();
                if (oldString.charAt(i) == newString.charAt(j)) {
                    StringDiff stringDiff = new StringDiff(getNext.apply(i + 1, j + 1));
                    stringDiff.incrementCount();
                    if (!stringDiff.groupsOld.isEmpty() && i + 1 == stringDiff.groupsOld.peek()[0]) {
                        --stringDiff.groupsOld.peek()[0];
                    } else {
                        stringDiff.groupsOld.push(new int[] { i, i + 1 });
                    }

                    if (!stringDiff.groupsNew.isEmpty() && j + 1 == stringDiff.groupsNew.peek()[0]) {
                        --stringDiff.groupsNew.peek()[0];
                    } else {
                        stringDiff.groupsNew.push(new int[] { j, j + 1 });
                    }
                    next.add(stringDiff);
                }
                next.add(getNext.apply(i + 1, j + 1));
                next.add(getNext.apply(i, j + 1));
                next.add(getNext.apply(i + 1, j));
                memo[i][j] = next.stream().max(StringDiff::compareTo).get();
            }
        }

        List<Group> oldGroups = memo[0][0].getGroupsOld().stream().map(Group::new).collect(Collectors.toList());
        List<Group> newGroups = memo[0][0].getGroupsNew().stream().map(Group::new).collect(Collectors.toList());
        Stream.of(oldGroups, newGroups).forEach(Collections::reverse);
        return new Result(oldGroups, newGroups);
    }

    @Getter
    public static class Result {
        private final List<Group> oldStringGroup;

        private final List<Group> newStringGroup;

        private Result(List<Group> oldStringGroup, List<Group> newStringGroup) {
            this.oldStringGroup = oldStringGroup;
            this.newStringGroup = newStringGroup;
        }
    }

    @Getter
    public static class Group {
        private final int startIndex;

        private final int endIndex;

        private Group(int[] indices) {
            this.startIndex = indices[0];
            this.endIndex = indices[1];
        }

        public String fromString(String string) {
            return string.substring(startIndex, endIndex);
        }
    }
}
