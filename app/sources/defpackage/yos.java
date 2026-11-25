package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function0;
import kotlin.text.c;

/* JADX INFO: loaded from: classes4.dex */
public final class yos implements Function0 {
    public final /* synthetic */ byte b;
    public final String c;

    public /* synthetic */ yos(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        byte b = this.b;
        String str2 = this.c;
        switch (b) {
            case 0:
                String strO = u.o(new StringBuilder(), k2x.m.a.a, CoreConstants.DOT);
                str = c.t(str2, strO, false) ? strO : null;
                return str == null ? "" : str;
            default:
                String strO2 = u.o(new StringBuilder(), k2x.k.a.a, CoreConstants.DOT);
                str = c.t(str2, strO2, false) ? strO2 : null;
                return str == null ? "" : str;
        }
    }
}
