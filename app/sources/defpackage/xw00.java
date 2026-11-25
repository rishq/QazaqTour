package defpackage;

import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public interface xw00 {
    static vw00 a(xw00 xw00Var, LocalDate localDate, int i, int i2) {
        if ((i2 & 1) != 0) {
            localDate = xw00Var.c();
        }
        if ((i2 & 2) != 0) {
            i = xw00Var.b();
        }
        xw00Var.getClass();
        return new vw00(localDate, i);
    }

    int b();

    LocalDate c();
}
