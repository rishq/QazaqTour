package defpackage;

import androidx.fragment.app.y;
import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m38 implements p61 {
    public final /* synthetic */ byte b = 0;
    public final ConnectPermissionPromptFragment c;
    public final dor d;
    public final dor e;
    public final dor f;
    public final dor g;

    public m38(p28 p28Var, qy7 qy7Var, fb20 fb20Var, ConnectPermissionPromptFragment connectPermissionPromptFragment) {
        this.c = connectPermissionPromptFragment;
        this.d = il9.b(new k28(p28Var, this, 1, (byte) 23));
        this.e = il9.b(new k28(p28Var, this, 0, (byte) 23));
        this.f = gdw.a(new k28(p28Var, this, 3, (byte) 23));
        this.g = gdw.a(new k28(p28Var, this, 2, (byte) 23));
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        dor dorVar = this.g;
        dor dorVar2 = this.e;
        switch (b) {
            case 0:
                ConnectPermissionPromptFragment connectPermissionPromptFragment = (ConnectPermissionPromptFragment) obj;
                connectPermissionPromptFragment.b = new j16((y) dorVar2.get());
                connectPermissionPromptFragment.c = new c9c();
                connectPermissionPromptFragment.d = (aqu) dorVar.get();
                break;
            default:
                ConnectPermissionPromptFragment connectPermissionPromptFragment2 = (ConnectPermissionPromptFragment) obj;
                connectPermissionPromptFragment2.b = new j16((y) dorVar2.get());
                connectPermissionPromptFragment2.c = new c9c();
                connectPermissionPromptFragment2.d = (aqu) dorVar.get();
                break;
        }
    }

    public m38(p28 p28Var, q18 q18Var, fb20 fb20Var, ConnectPermissionPromptFragment connectPermissionPromptFragment) {
        this.c = connectPermissionPromptFragment;
        this.d = il9.b(new k28(p28Var, this, 1, (byte) 22));
        this.e = il9.b(new k28(p28Var, this, 0, (byte) 22));
        this.f = gdw.a(new k28(p28Var, this, 3, (byte) 22));
        this.g = gdw.a(new k28(p28Var, this, 2, (byte) 22));
    }
}
