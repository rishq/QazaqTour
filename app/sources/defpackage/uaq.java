package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uaq {
    public static final Set d = w52.a0(new Integer[]{402, 404});
    public final lpv a;
    public final yza b;
    public final gaq c;

    public uaq(lpv lpvVar, yza yzaVar, gaq gaqVar) {
        lpvVar.getClass();
        yzaVar.getClass();
        this.a = lpvVar;
        this.b = yzaVar;
        this.c = gaqVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (defpackage.uaq.d.contains(java.lang.Integer.valueOf(((com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException) r14).b)) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r14, defpackage.yk6 r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.taq
            if (r0 == 0) goto L13
            r0 = r15
            taq r0 = (defpackage.taq) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            taq r0 = new taq
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2c
            defpackage.hzg.W(r15)
            gct r15 = (defpackage.gct) r15
            java.lang.Object r13 = r15.b
            goto L58
        L2c:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r3
        L32:
            defpackage.hzg.W(r15)
            f4k r15 = new f4k
            r2 = 10
            r15.<init>(r13, r14, r3, r2)
            y61 r5 = new y61
            r11 = 4
            r12 = 15
            r6 = 2
            gaq r7 = r13.c
            java.lang.Class<gaq> r8 = defpackage.gaq.class
            java.lang.String r9 = "from"
            java.lang.String r10 = "from(Lcom/qazaqtour/shared/page/ui/data/envelope/TrendingTopSightPhotosDto;)Lcom/qazaqtour/shared/page/ui/domain/foryou/model/PhotoStory;"
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r0.j = r4
            yza r13 = r13.b
            java.lang.Object r13 = r13.a(r15, r5, r0)
            if (r13 != r1) goto L58
            return r1
        L58:
            java.lang.Throwable r14 = defpackage.gct.b(r13)
            if (r14 != 0) goto L75
            daq r13 = (defpackage.daq) r13
            java.util.ArrayList r14 = r13.b
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L69
            goto L89
        L69:
            waq r14 = new waq
            java.lang.String r15 = r13.a
            java.util.ArrayList r0 = r13.b
            haq r13 = r13.c
            r14.<init>(r15, r0, r13)
            return r14
        L75:
            boolean r13 = r14 instanceof com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException
            if (r13 == 0) goto L8c
            com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException r14 = (com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException) r14
            int r13 = r14.b
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.util.Set r14 = defpackage.uaq.d
            boolean r13 = r14.contains(r13)
            if (r13 == 0) goto L8c
        L89:
            xaq r13 = defpackage.xaq.a
            return r13
        L8c:
            vaq r13 = defpackage.vaq.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uaq.a(java.lang.String, yk6):java.lang.Object");
    }
}
