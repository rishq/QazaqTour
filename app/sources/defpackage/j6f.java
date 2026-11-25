package defpackage;

import com.qazaqtour.infra.permissions.android.PermissionDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j6f implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ j6f(Function0 function0, Function0 function1, byte b) {
        this.b = b;
        this.c = function0;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function0 function0 = this.d;
        Function0 function1 = this.c;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    function1.invoke();
                } else {
                    function0.invoke();
                }
                break;
            case 1:
                PermissionDialog permissionDialog = (PermissionDialog) obj;
                permissionDialog.getClass();
                permissionDialog.s = function1;
                permissionDialog.t = function0;
                break;
            case 2:
                PermissionDialog permissionDialog2 = (PermissionDialog) obj;
                permissionDialog2.getClass();
                permissionDialog2.s = function1;
                permissionDialog2.t = function0;
                break;
            case 3:
                qjy qjyVar = (qjy) obj;
                function1.invoke();
                if (function0 != null ? ((Boolean) function0.invoke()).booleanValue() : true) {
                    qjyVar.close();
                }
                break;
            default:
                qjy qjyVar2 = (qjy) obj;
                function1.invoke();
                if (function0 != null ? ((Boolean) function0.invoke()).booleanValue() : true) {
                    qjyVar2.close();
                }
                break;
        }
        return Unit.a;
    }
}
