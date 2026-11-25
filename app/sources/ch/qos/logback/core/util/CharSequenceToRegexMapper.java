package ch.qos.logback.core.util;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.ct10;
import defpackage.d6e;
import defpackage.k530;
import java.text.DateFormatSymbols;

/* JADX INFO: loaded from: classes.dex */
class CharSequenceToRegexMapper {
    DateFormatSymbols symbols = DateFormatSymbols.getInstance();

    public static int[] findMinMaxLengthsInSymbols(String[] strArr) {
        int iMin = Integer.MAX_VALUE;
        int iMax = 0;
        for (String str : strArr) {
            int length = str.length();
            if (length != 0) {
                iMin = Math.min(iMin, length);
                iMax = Math.max(iMax, length);
            }
        }
        return new int[]{iMin, iMax};
    }

    private String getRegexForAmPms() {
        return symbolArrayToRegex(this.symbols.getAmPmStrings());
    }

    private String getRegexForLongDaysOfTheWeek() {
        return symbolArrayToRegex(this.symbols.getWeekdays());
    }

    private String getRegexForLongMonths() {
        return symbolArrayToRegex(this.symbols.getMonths());
    }

    private String getRegexForShortDaysOfTheWeek() {
        return symbolArrayToRegex(this.symbols.getShortWeekdays());
    }

    private String number(int i) {
        return d6e.h(i, "\\d{", "}");
    }

    private String symbolArrayToRegex(String[] strArr) {
        int[] iArrFindMinMaxLengthsInSymbols = findMinMaxLengthsInSymbols(strArr);
        StringBuilder sb = new StringBuilder(".{");
        sb.append(iArrFindMinMaxLengthsInSymbols[0]);
        sb.append(",");
        return d6e.q(sb, "}", iArrFindMinMaxLengthsInSymbols[1]);
    }

    public String getRegexForShortMonths() {
        return symbolArrayToRegex(this.symbols.getShortMonths());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public String toRegex(CharSequenceState charSequenceState) {
        String str;
        StringBuilder sb;
        int i = charSequenceState.occurrences;
        char c = charSequenceState.c;
        if (c != 'y') {
            if (c == 'z') {
                return ".*";
            }
            switch (c) {
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    if (i == 1) {
                        return "";
                    }
                    str = "Too many single quotes";
                    k530.f(str);
                    return null;
                case '.':
                    return "\\.";
                case 'K':
                case 'S':
                case 'W':
                case 'd':
                case SyslogConstants.LOG_AUDIT /* 104 */:
                case 'k':
                case 'm':
                case 's':
                case 'w':
                    break;
                case 'M':
                    if (i <= 2) {
                        return number(i);
                    }
                    return i == 3 ? getRegexForShortMonths() : getRegexForLongMonths();
                case 'Z':
                    return "(\\+|-)\\d{4}";
                case '\\':
                    str = "Forward slashes are not allowed";
                    k530.f(str);
                    return null;
                case 'a':
                    return getRegexForAmPms();
                default:
                    switch (c) {
                        case 'D':
                        case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                        case SyslogConstants.LOG_CRON /* 72 */:
                            break;
                        case 'E':
                            return i >= 4 ? getRegexForLongDaysOfTheWeek() : getRegexForShortDaysOfTheWeek();
                        case 'G':
                            return ".*";
                        default:
                            if (i == 1) {
                                sb = new StringBuilder("");
                                sb.append(c);
                            } else {
                                sb = new StringBuilder();
                                sb.append(c);
                                sb.append("{");
                                sb.append(i);
                                sb.append("}");
                            }
                            return sb.toString();
                    }
                    break;
            }
        }
        return number(i);
    }
}
