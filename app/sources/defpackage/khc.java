package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.interactions.FeatureState;
import com.mapbox.maps.interactions.FeatureStateKt;
import com.mapbox.maps.interactions.FeaturesetFeature;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class khc {
    public FeaturesetFeature a;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(obk obkVar, yk6 yk6Var) {
        ihc ihcVar;
        if (yk6Var instanceof ihc) {
            ihcVar = (ihc) yk6Var;
            int i = ihcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ihcVar.j = i - Level.ALL_INT;
            } else {
                ihcVar = new ihc(this, yk6Var);
            }
        } else {
            ihcVar = new ihc(this, yk6Var);
        }
        Object obj = ihcVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = ihcVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            FeaturesetFeature featuresetFeature = this.a;
            if (featuresetFeature != null) {
                FeatureState FeatureState = FeatureStateKt.FeatureState(new rjb((byte) 23));
                ihcVar.j = 1;
                if (obkVar.e(featuresetFeature, FeatureState, ihcVar) == obj2) {
                    return obj2;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        this.a = null;
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (r9.e(r10, r11, r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
    
        if (r11 == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.obk r9, com.mapbox.maps.interactions.FeaturesetFeature r10, defpackage.yk6 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.jhc
            if (r0 == 0) goto L13
            r0 = r11
            jhc r0 = (defpackage.jhc) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            jhc r0 = new jhc
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L31
            com.mapbox.maps.interactions.FeaturesetFeature r9 = r0.i
            defpackage.hzg.W(r11)
            goto Laa
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r6
        L37:
            com.mapbox.maps.interactions.FeaturesetFeature r10 = r0.i
            obk r9 = r0.h
            defpackage.hzg.W(r11)
            goto L8f
        L3f:
            defpackage.hzg.W(r11)
            goto L70
        L43:
            defpackage.hzg.W(r11)
            com.mapbox.maps.interactions.FeaturesetFeature r11 = r8.a
            if (r11 == 0) goto L75
            com.mapbox.maps.FeaturesetFeatureId r2 = r11.getId()
            com.mapbox.maps.FeaturesetFeatureId r7 = r10.getId()
            boolean r2 = kotlin.jvm.internal.Intrinsics.f(r2, r7)
            if (r2 == 0) goto L75
            rjb r11 = new rjb
            r2 = 24
            r11.<init>(r2)
            com.mapbox.maps.interactions.FeatureState r11 = com.mapbox.maps.interactions.FeatureStateKt.FeatureState(r11)
            r0.h = r6
            r0.i = r6
            r0.l = r5
            java.lang.Object r9 = r9.e(r10, r11, r0)
            if (r9 != r1) goto L70
            goto La8
        L70:
            r8.a = r6
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L75:
            if (r11 == 0) goto L91
            rjb r2 = new rjb
            r5 = 25
            r2.<init>(r5)
            com.mapbox.maps.interactions.FeatureState r2 = com.mapbox.maps.interactions.FeatureStateKt.FeatureState(r2)
            r0.h = r9
            r0.i = r10
            r0.l = r4
            java.lang.Object r11 = r9.e(r11, r2, r0)
            if (r11 != r1) goto L8f
            goto La8
        L8f:
            com.mapbox.bindgen.Expected r11 = (com.mapbox.bindgen.Expected) r11
        L91:
            rjb r11 = new rjb
            r2 = 26
            r11.<init>(r2)
            com.mapbox.maps.interactions.FeatureState r11 = com.mapbox.maps.interactions.FeatureStateKt.FeatureState(r11)
            r0.h = r6
            r0.i = r10
            r0.l = r3
            java.lang.Object r9 = r9.e(r10, r11, r0)
            if (r9 != r1) goto La9
        La8:
            return r1
        La9:
            r9 = r10
        Laa:
            r8.a = r9
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.khc.b(obk, com.mapbox.maps.interactions.FeaturesetFeature, yk6):java.lang.Object");
    }
}
