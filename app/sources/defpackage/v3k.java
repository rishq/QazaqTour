package defpackage;

import android.view.View;
import android.view.Window;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v3k extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3k(Window window, View view, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 26;
        this.j = window;
        this.k = view;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new v3k((g4k) this.j, continuation, obj2, (byte) 0);
            case 1:
                return new v3k((g4k) this.j, continuation, obj2, (byte) 1);
            case 2:
                return new v3k(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new v3k((g4k) this.j, continuation, obj2, (byte) 3);
            case 4:
                return new v3k(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new v3k(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new v3k(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new v3k(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new v3k(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new v3k(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new v3k(this.j, obj2, continuation, (byte) 10);
            case 11:
                return new v3k(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new v3k(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new v3k((j) this.j, (ojr) obj2, continuation, HttpConstants.CR);
            case 14:
                return new v3k(this.j, obj2, continuation, (byte) 14);
            case 15:
                return new v3k(this.j, obj2, continuation, (byte) 15);
            case 16:
                return new v3k(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new v3k(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new v3k(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new v3k(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new v3k(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new v3k(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new v3k(this.j, obj2, continuation, (byte) 22);
            case 23:
                v3k v3kVar = new v3k((jhk) obj2, continuation);
                v3kVar.j = obj;
                return v3kVar;
            case 24:
                return new v3k(this.j, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new v3k(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new v3k((Window) this.j, (View) obj2, this.i, continuation);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new v3k(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new v3k(this.j, obj2, continuation, (byte) 28);
            default:
                return new v3k(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((v3k) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((v3k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x04fb, code lost:
    
        if ((r0 instanceof defpackage.sjr) != false) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 2106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v3k.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3k(jhk jhkVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 23;
        this.k = jhkVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v3k(g4k g4kVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = g4kVar;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v3k(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
