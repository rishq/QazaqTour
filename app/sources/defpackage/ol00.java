package defpackage;

import java.time.DayOfWeek;
import java.time.Month;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ol00 {
    public final hz0 a;

    public ol00(hz0 hz0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
    }

    public static sx0 a(DayOfWeek dayOfWeek) {
        switch (nl00.a[dayOfWeek.ordinal()]) {
            case 1:
                return sx0.Mon;
            case 2:
                return sx0.Tue;
            case 3:
                return sx0.Wed;
            case 4:
                return sx0.Thu;
            case 5:
                return sx0.Fri;
            case 6:
                return sx0.Sat;
            case 7:
                return sx0.Sun;
            default:
                k530.a();
                return null;
        }
    }

    public static wx0 b(int i) {
        switch (i) {
            case 6:
                return wx0.Am6;
            case 7:
                return wx0.Am7;
            case 8:
                return wx0.Am8;
            case 9:
                return wx0.Am9;
            case 10:
                return wx0.Am10;
            case 11:
                return wx0.Am11;
            case 12:
                return wx0.Pm12;
            case 13:
                return wx0.Pm1;
            case 14:
                return wx0.Pm2;
            case 15:
                return wx0.Pm3;
            case 16:
                return wx0.Pm4;
            case 17:
                return wx0.Pm5;
            case 18:
                return wx0.Pm6;
            default:
                return wx0.Unknown;
        }
    }

    public static yx0 c(Month month) {
        switch (nl00.b[month.ordinal()]) {
            case 1:
                return yx0.Jan;
            case 2:
                return yx0.Feb;
            case 3:
                return yx0.Mar;
            case 4:
                return yx0.Apr;
            case 5:
                return yx0.May;
            case 6:
                return yx0.Jun;
            case 7:
                return yx0.Jul;
            case 8:
                return yx0.Aug;
            case 9:
                return yx0.Sep;
            case 10:
                return yx0.Oct;
            case 11:
                return yx0.Nov;
            case 12:
                return yx0.Dec;
            default:
                k530.a();
                return null;
        }
    }
}
