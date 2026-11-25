package defpackage;

import android.content.res.Configuration;
import android.text.format.DateFormat;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class gbc {
    public static final DayOfWeek a = DayOfWeek.MONDAY;

    public static final tfg a(rk5 rk5Var) {
        cpy cpyVarE;
        wce wceVar = (wce) rk5Var;
        Locale locale = ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).getLocales().get(0);
        bpy bpyVar = new bpy(R.string.fall_foliage_week_current);
        uhl uhlVarU = hvo.u(p510.Z(wceVar).i, wceVar, 0);
        boolean zF = wceVar.f(((Number) uhlVarU.getValue()).intValue()) | wceVar.h(locale);
        Object objO0 = wceVar.o0();
        if (zF || objO0 == qk5.a) {
            locale.getClass();
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "MMMd"), locale);
            dateTimeFormatterOfPattern.getClass();
            LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.previousOrSame(a));
            int iIntValue = ((Number) uhlVarU.getValue()).intValue();
            ArrayList arrayList = new ArrayList(iIntValue);
            for (int i = 0; i < iIntValue; i++) {
                LocalDate localDatePlusWeeks = localDateWith.plusWeeks(i);
                String str = localDatePlusWeeks.format(DateTimeFormatter.ISO_LOCAL_DATE);
                str.getClass();
                if (i == 0) {
                    cpyVarE = bpyVar;
                } else {
                    String str2 = localDatePlusWeeks.format(dateTimeFormatterOfPattern);
                    apy apyVarG = yjx.g(str2, str2);
                    String str3 = localDatePlusWeeks.plusDays(6L).format(dateTimeFormatterOfPattern);
                    str3.getClass();
                    cpyVarE = dpy.e(R.string.fall_foliage_week_range, apyVarG, new apy(str3));
                }
                vu9 vu9Var = wu9.c;
                long jH0 = bb20.H0(localDatePlusWeeks.toEpochDay(), cv9.DAYS);
                int i2 = xty.b;
                arrayList.add(new vnd(str, cpyVarE, jH0));
            }
            objO0 = isg.c0(arrayList);
            wceVar.R0(objO0);
        }
        return (tfg) objO0;
    }
}
