package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kyj {
    public final v2y a;
    public final v2y b;
    public final v2y c;

    public kyj() {
        final byte b = 0;
        this.a = myh.b(new Function0(this) { // from class: dyj
            public final /* synthetic */ kyj c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                boolean z = true;
                kyj kyjVar = this.c;
                switch (b2) {
                    case 0:
                        if (!kyjVar.equals(eyj.d) && !kyjVar.equals(jyj.d) && !(kyjVar instanceof iyj) && !kyjVar.equals(fyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        if (!kyjVar.equals(eyj.d) && !(kyjVar instanceof iyj) && !kyjVar.equals(fyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (!kyjVar.equals(hyj.d) && !kyjVar.equals(gyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final byte b2 = 1;
        this.b = myh.b(new Function0(this) { // from class: dyj
            public final /* synthetic */ kyj c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                boolean z = true;
                kyj kyjVar = this.c;
                switch (b3) {
                    case 0:
                        if (!kyjVar.equals(eyj.d) && !kyjVar.equals(jyj.d) && !(kyjVar instanceof iyj) && !kyjVar.equals(fyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        if (!kyjVar.equals(eyj.d) && !(kyjVar instanceof iyj) && !kyjVar.equals(fyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (!kyjVar.equals(hyj.d) && !kyjVar.equals(gyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final byte b3 = 2;
        this.c = myh.b(new Function0(this) { // from class: dyj
            public final /* synthetic */ kyj c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                boolean z = true;
                kyj kyjVar = this.c;
                switch (b4) {
                    case 0:
                        if (!kyjVar.equals(eyj.d) && !kyjVar.equals(jyj.d) && !(kyjVar instanceof iyj) && !kyjVar.equals(fyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        if (!kyjVar.equals(eyj.d) && !(kyjVar instanceof iyj) && !kyjVar.equals(fyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (!kyjVar.equals(hyj.d) && !kyjVar.equals(gyj.d)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
    }

    public final float a() {
        if (this instanceof iyj) {
            return ((iyj) this).d;
        }
        return equals(fyj.d) ? 0.94017094f : 0.12820514f;
    }

    public String toString() {
        if (equals(hyj.d)) {
            return "INIT";
        }
        if (equals(eyj.d)) {
            return "ARROW_DOWN";
        }
        if (equals(jyj.d)) {
            return "SPINNER_INDETERMINATE";
        }
        if (this instanceof iyj) {
            return super.toString();
        }
        if (equals(fyj.d)) {
            return "COMPLETE";
        }
        if (equals(gyj.d)) {
            return "ERROR";
        }
        k530.a();
        return null;
    }
}
