package defpackage;

import android.graphics.Bitmap;
import ch.qos.logback.core.CoreConstants;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hu3 {
    public final xvh a;
    public final xvh b;
    public final long c;
    public final long d;
    public final boolean e;
    public final vkf f;

    public hu3(j1s j1sVar) {
        f2i f2iVar = f2i.NONE;
        final byte b = 0;
        this.a = myh.a(f2iVar, new Function0(this) { // from class: gu3
            public final /* synthetic */ hu3 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                hu3 hu3Var = this.c;
                switch (b2) {
                    case 0:
                        at3 at3Var = at3.n;
                        return isg.S(hu3Var.f);
                    default:
                        String strF = hu3Var.f.f("Content-Type");
                        if (strF == null) {
                            return null;
                        }
                        Pattern pattern = usk.e;
                        try {
                            return eo1.s(strF);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        final char c = 1 == true ? 1 : 0;
        this.b = myh.a(f2iVar, new Function0(this) { // from class: gu3
            public final /* synthetic */ hu3 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = c;
                hu3 hu3Var = this.c;
                switch (b2) {
                    case 0:
                        at3 at3Var = at3.n;
                        return isg.S(hu3Var.f);
                    default:
                        String strF = hu3Var.f.f("Content-Type");
                        if (strF == null) {
                            return null;
                        }
                        Pattern pattern = usk.e;
                        try {
                            return eo1.s(strF);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        this.c = Long.parseLong(j1sVar.J(Long.MAX_VALUE));
        this.d = Long.parseLong(j1sVar.J(Long.MAX_VALUE));
        this.e = Integer.parseInt(j1sVar.J(Long.MAX_VALUE)) > 0;
        int i = Integer.parseInt(j1sVar.J(Long.MAX_VALUE));
        lb1 lb1Var = new lb1((byte) 4);
        for (int i2 = 0; i2 < i; i2++) {
            String strJ = j1sVar.J(Long.MAX_VALUE);
            Bitmap.Config[] configArr = i.a;
            int iQ = StringsKt.Q(strJ, CoreConstants.COLON_CHAR, 0, 6);
            if (iQ == -1) {
                wg3.l("Unexpected header: ".concat(strJ));
                throw null;
            }
            lb1Var.h(StringsKt.r0(strJ.substring(0, iQ)).toString(), strJ.substring(iQ + 1));
        }
        this.f = lb1Var.k();
    }

    public final void a(i1s i1sVar) {
        i1sVar.h0(this.c);
        i1sVar.writeByte(10);
        i1sVar.h0(this.d);
        i1sVar.writeByte(10);
        i1sVar.h0(this.e ? 1L : 0L);
        i1sVar.writeByte(10);
        vkf vkfVar = this.f;
        i1sVar.h0(vkfVar.size());
        i1sVar.writeByte(10);
        int size = vkfVar.size();
        for (int i = 0; i < size; i++) {
            i1sVar.L(vkfVar.k(i));
            i1sVar.L(": ");
            i1sVar.L(vkfVar.p(i));
            i1sVar.writeByte(10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hu3(kbt kbtVar) {
        f2i f2iVar = f2i.NONE;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.a = myh.a(f2iVar, new Function0(this) { // from class: gu3
            public final /* synthetic */ hu3 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = objArr;
                hu3 hu3Var = this.c;
                switch (b2) {
                    case 0:
                        at3 at3Var = at3.n;
                        return isg.S(hu3Var.f);
                    default:
                        String strF = hu3Var.f.f("Content-Type");
                        if (strF == null) {
                            return null;
                        }
                        Pattern pattern = usk.e;
                        try {
                            return eo1.s(strF);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        final byte b = 1;
        this.b = myh.a(f2iVar, new Function0(this) { // from class: gu3
            public final /* synthetic */ hu3 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                hu3 hu3Var = this.c;
                switch (b2) {
                    case 0:
                        at3 at3Var = at3.n;
                        return isg.S(hu3Var.f);
                    default:
                        String strF = hu3Var.f.f("Content-Type");
                        if (strF == null) {
                            return null;
                        }
                        Pattern pattern = usk.e;
                        try {
                            return eo1.s(strF);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        this.c = kbtVar.l;
        this.d = kbtVar.m;
        this.e = kbtVar.f != null;
        this.f = kbtVar.g;
    }
}
