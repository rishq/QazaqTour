package com.alltrails.shared.premium.upsell.ui.embedded;

import defpackage.jhv;
import defpackage.lwx;
import defpackage.svz;
import defpackage.to6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends lwx implements Function2 {
    public long h;
    public byte i;
    public final /* synthetic */ jhv j;
    public final /* synthetic */ svz k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(jhv jhvVar, svz svzVar, Continuation continuation) {
        super(2, continuation);
        this.j = jhvVar;
        this.k = svzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x0125  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        if (r2.i(r3, r21) == r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012f, code lost:
    
        if (r7.C6(r2, r21) == r1) goto L59;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alltrails.shared.premium.upsell.ui.embedded.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
