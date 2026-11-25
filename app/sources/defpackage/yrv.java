package defpackage;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yrv {
    public final a0t a;
    public final Function0 b;
    public final String c;
    public int d;
    public prv e;

    public yrv() {
        a0t a0tVar = a0t.t;
        xrv xrvVar = xrv.b;
        this.a = a0tVar;
        this.b = xrvVar;
        this.c = a();
        this.d = -1;
    }

    public final String a() {
        String string = ((UUID) this.b.invoke()).toString();
        string.getClass();
        String lowerCase = c.q(string, "-", "", false).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public final prv b() {
        prv prvVar = this.e;
        if (prvVar != null) {
            return prvVar;
        }
        Intrinsics.l("currentSession");
        throw null;
    }
}
