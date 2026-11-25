package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vv5 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ fw5 d;

    public /* synthetic */ vv5(add addVar, fw5 fw5Var, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = fw5Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        uv5 uv5Var;
        int i;
        yv5 yv5Var;
        int i2;
        ew5 ew5Var;
        byte b = this.b;
        add addVar = this.c;
        fw5 fw5Var = this.d;
        pen penVar = null;
        switch (b) {
            case 0:
                if (continuation instanceof uv5) {
                    uv5Var = (uv5) continuation;
                    int i3 = uv5Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        uv5Var.i = i3 - Level.ALL_INT;
                    } else {
                        uv5Var = new uv5(this, continuation);
                    }
                } else {
                    uv5Var = new uv5(this, continuation);
                }
                Object obj2 = uv5Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i4 = uv5Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig = ((ow5) obj).c;
                    if (connectionIntegrationsFragmentConfig instanceof ConnectionIntegrationsFragmentConfig.Contacts) {
                        i = R.string.connect_contacts_allow_access;
                    } else {
                        if (!(connectionIntegrationsFragmentConfig instanceof ConnectionIntegrationsFragmentConfig.Facebook)) {
                            k530.a();
                            return null;
                        }
                        i = R.string.connect_facebook_sync_title;
                    }
                    String string = fw5Var.b.getString(i);
                    uv5Var.i = 1;
                    if (addVar.emit(string, uv5Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof yv5) {
                    yv5Var = (yv5) continuation;
                    int i5 = yv5Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        yv5Var.i = i5 - Level.ALL_INT;
                    } else {
                        yv5Var = new yv5(this, continuation);
                    }
                } else {
                    yv5Var = new yv5(this, continuation);
                }
                Object obj3 = yv5Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i6 = yv5Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig2 = ((ow5) obj).c;
                    if (connectionIntegrationsFragmentConfig2 instanceof ConnectionIntegrationsFragmentConfig.Contacts) {
                        i2 = R.string.connect_contacts_description;
                    } else {
                        if (!(connectionIntegrationsFragmentConfig2 instanceof ConnectionIntegrationsFragmentConfig.Facebook)) {
                            k530.a();
                            return null;
                        }
                        i2 = R.string.connect_facebook_sync_description;
                    }
                    String string2 = fw5Var.b.getString(i2);
                    yv5Var.i = 1;
                    if (addVar.emit(string2, yv5Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            default:
                Context context = fw5Var.b;
                if (continuation instanceof ew5) {
                    ew5Var = (ew5) continuation;
                    int i7 = ew5Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        ew5Var.i = i7 - Level.ALL_INT;
                    } else {
                        ew5Var = new ew5(this, continuation);
                    }
                } else {
                    ew5Var = new ew5(this, continuation);
                }
                Object obj4 = ew5Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i8 = ew5Var.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    if (((ow5) obj).b.equals(e0t.f)) {
                        String string3 = context.getString(R.string.feed_no_service_null_state_title);
                        string3.getClass();
                        String string4 = context.getString(R.string.feed_no_service_null_state_message);
                        string4.getClass();
                        int i9 = SyslogConstants.LOG_CLOCK;
                        penVar = new pen(R.drawable.illustration_denali_tent, string3, string4, (String) null, 0.0f, 0.0f, i9);
                    }
                    ew5Var.i = 1;
                    if (addVar.emit(penVar, ew5Var) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
        }
    }
}
