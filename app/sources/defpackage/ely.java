package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ely implements ozu {
    public final /* synthetic */ ozu a;
    public final k49 b;
    public final k49 c;

    public ely(ozu ozuVar, final fly flyVar) {
        this.a = ozuVar;
        final byte b = 0;
        this.b = pqw.b(new Function0() { // from class: dly
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                fly flyVar2 = flyVar;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(flyVar2.a() < flyVar2.b.g());
                    default:
                        return Boolean.valueOf(flyVar2.a() > 0.0f);
                }
            }
        });
        final byte b2 = 1;
        this.c = pqw.b(new Function0() { // from class: dly
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                fly flyVar2 = flyVar;
                switch (b3) {
                    case 0:
                        return Boolean.valueOf(flyVar2.a() < flyVar2.b.g());
                    default:
                        return Boolean.valueOf(flyVar2.a() > 0.0f);
                }
            }
        });
    }

    @Override // defpackage.ozu
    public final Object a(fil filVar, Function2 function2, Continuation continuation) {
        return this.a.a(filVar, function2, continuation);
    }

    @Override // defpackage.ozu
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.ozu
    public final boolean c() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final boolean d() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final float e(float f) {
        return this.a.e(f);
    }
}
