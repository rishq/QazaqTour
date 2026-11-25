package defpackage;

import java.util.EnumSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zmw {
    public static EnumSet a(long j) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(anw.class);
        for (anw anwVar : anw.c) {
            if ((anwVar.getValue() & j) != 0) {
                enumSetNoneOf.add(anwVar);
            }
        }
        enumSetNoneOf.getClass();
        return enumSetNoneOf;
    }
}
