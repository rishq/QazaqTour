package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dh8 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ dh8(int i, Function0 function0, Function0 function1, boolean z) {
        this.b = (byte) 2;
        this.d = function0;
        this.e = function1;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.e;
        Function0 function1 = this.d;
        boolean z = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Function0 function2 = this.e;
                    if (z) {
                        wceVar.F0(1872818517);
                        l7l l7lVar = l7l.b;
                        o7l o7lVarT = e78.T(l7lVar, "DecisionDrawer.OptionInviteCollaborators");
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        nh60.f(bx8.F, new bpy(R.string.collab_list_drawer_invite_collaborators_title), new bpy(R.string.collab_list_drawer_invite_collaborators_description), this.d, o7lVarT, wceVar, 24576);
                        nh60.f(new w8g(R.drawable.ic_denali_link), new bpy(R.string.collab_list_drawer_share_the_list_title), new bpy(R.string.collab_list_drawer_share_description), function2, e78.T(l7lVar, "DecisionDrawer.OptionShareList"), wceVar, 24576);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1873659175);
                        wceVar.w(false);
                        function2.invoke();
                    }
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                num.getClass();
                nh60.g(p45.i0(1), rk5Var, function1, function0, z);
                break;
            case 2:
                num.getClass();
                l3j.m(p45.i0(1), rk5Var, function1, function0, z);
                break;
            default:
                num.getClass();
                j61.q(p45.i0(1), rk5Var, function1, function0, z);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dh8(Function0 function0, boolean z, Function0 function1) {
        this.b = (byte) 0;
        this.c = z;
        this.d = function0;
        this.e = function1;
    }

    public /* synthetic */ dh8(boolean z, Function0 function0, Function0 function1, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
        this.e = function1;
    }
}
