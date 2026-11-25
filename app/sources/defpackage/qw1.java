package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qw1 implements add {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ uhl d;

    public qw1(uhl uhlVar, Function1 function1) {
        this.d = uhlVar;
        this.c = function1;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        eg2 eg2Var;
        byte b = this.b;
        uhl uhlVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                ivu ivuVar = (ivu) uhlVar.getValue();
                if (ivuVar != null) {
                    qq qqVar = new qq(function1, (byte) 9);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(ivuVar.getWidth(), ivuVar.getHeight(), Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    PixelCopy.request(ivuVar, bitmapCreateBitmap, new mw1(qqVar, bitmapCreateBitmap, (byte) 0), new Handler(Looper.getMainLooper()));
                }
                break;
            default:
                String str = (String) ((nml) obj).c.c.e;
                boolean zF = Intrinsics.f(str, "auth_initial_screen");
                bg2 bg2Var = bg2.b;
                if (zF) {
                    eg2Var = bg2Var;
                } else if (Intrinsics.f(str, "enter_email_address")) {
                    eg2Var = yf2.b;
                } else if (Intrinsics.f(str, "register_with_email")) {
                    eg2Var = dg2.b;
                } else if (Intrinsics.f(str, "enter_name")) {
                    eg2Var = zf2.b;
                } else if (Intrinsics.f(str, "login_with_email")) {
                    eg2Var = cg2.b;
                } else {
                    eg2Var = Intrinsics.f(str, "forgot_password") ? ag2.b : null;
                }
                if (eg2Var != null) {
                    function1.invoke(new ef2(eg2Var));
                    uhlVar.setValue(Boolean.valueOf(eg2Var.equals(bg2Var)));
                }
                break;
        }
        return Unit.a;
    }

    public qw1(Function1 function1, uhl uhlVar) {
        this.c = function1;
        this.d = uhlVar;
    }
}
