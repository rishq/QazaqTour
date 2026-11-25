package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class goa extends lwx implements Function2 {
    public List h;
    public dbo i;
    public int j;
    public int k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ hoa n;
    public final /* synthetic */ aoa o;
    public final /* synthetic */ dbo p;
    public final /* synthetic */ List q;
    public final /* synthetic */ lxa r;
    public final /* synthetic */ rcg s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public goa(hoa hoaVar, aoa aoaVar, dbo dboVar, List list, lxa lxaVar, rcg rcgVar, Continuation continuation) {
        super(2, continuation);
        this.n = hoaVar;
        this.o = aoaVar;
        this.p = dboVar;
        this.q = list;
        this.r = lxaVar;
        this.s = rcgVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        goa goaVar = new goa(this.n, this.o, this.p, this.q, this.r, this.s, continuation);
        goaVar.m = obj;
        return goaVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((goa) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:21:0x008d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008b -> B:22:0x008e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r1 = r13.l
            lxa r2 = r13.r
            aoa r3 = r13.o
            r4 = 1
            if (r1 == 0) goto L27
            if (r1 != r4) goto L20
            int r1 = r13.k
            int r5 = r13.j
            dbo r6 = r13.i
            java.util.List r7 = r13.h
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r13.m
            to6 r8 = (defpackage.to6) r8
            defpackage.hzg.W(r14)
            goto L8e
        L20:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            r13 = 0
            return r13
        L27:
            defpackage.hzg.W(r14)
            java.lang.Object r14 = r13.m
            to6 r14 = (defpackage.to6) r14
            android.graphics.drawable.Drawable r1 = r3.a
            boolean r5 = r1 instanceof android.graphics.drawable.BitmapDrawable
            dbo r6 = r13.p
            if (r5 == 0) goto L4e
            r5 = r1
            android.graphics.drawable.BitmapDrawable r5 = (android.graphics.drawable.BitmapDrawable) r5
            android.graphics.Bitmap r5 = r5.getBitmap()
            android.graphics.Bitmap$Config r7 = r5.getConfig()
            if (r7 != 0) goto L45
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
        L45:
            android.graphics.Bitmap$Config[] r8 = defpackage.i.a
            boolean r7 = defpackage.w52.t(r7, r8)
            if (r7 == 0) goto L4e
            goto L5a
        L4e:
            android.graphics.Bitmap$Config r5 = r6.b
            dhw r7 = r6.d
            xtu r8 = r6.e
            boolean r9 = r6.f
            android.graphics.Bitmap r5 = defpackage.uwm.n(r1, r5, r7, r8, r9)
        L5a:
            r2.getClass()
            java.util.List r1 = r13.q
            r7 = r1
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
            r8 = 0
            r12 = r8
            r8 = r14
            r14 = r5
            r5 = r12
            r12 = r7
            r7 = r1
            r1 = r12
        L6e:
            if (r5 >= r1) goto L99
            java.lang.Object r9 = r7.get(r5)
            qo00 r9 = (defpackage.qo00) r9
            dhw r10 = r6.d
            r13.m = r8
            r11 = r7
            java.util.List r11 = (java.util.List) r11
            r13.h = r11
            r13.i = r6
            r13.j = r5
            r13.k = r1
            r13.l = r4
            android.graphics.Bitmap r14 = r9.a(r14, r10)
            if (r14 != r0) goto L8e
            return r0
        L8e:
            android.graphics.Bitmap r14 = (android.graphics.Bitmap) r14
            kotlin.coroutines.CoroutineContext r9 = r8.getCoroutineContext()
            defpackage.cn3.K(r9)
            int r5 = r5 + r4
            goto L6e
        L99:
            r2.getClass()
            rcg r13 = r13.s
            android.content.Context r13 = r13.a
            android.content.res.Resources r13 = r13.getResources()
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            r0.<init>(r13, r14)
            boolean r13 = r3.b
            b98 r14 = r3.c
            java.lang.String r1 = r3.d
            aoa r2 = new aoa
            r2.<init>(r0, r13, r14, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.goa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
