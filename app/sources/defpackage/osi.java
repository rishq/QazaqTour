package defpackage;

import android.content.Context;
import androidx.media3.ui.PlayerView;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class osi implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PlayerView c;

    public /* synthetic */ osi(PlayerView playerView, byte b) {
        this.b = b;
        this.c = playerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        final PlayerView playerView = this.c;
        Object[] objArr = 0;
        final byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o7l) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean zJ = wceVar.j(playerView);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        objO0 = new Function1() { // from class: qsi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                Context context = (Context) obj4;
                                switch (objArr2) {
                                    case 0:
                                        context.getClass();
                                        break;
                                    default:
                                        context.getClass();
                                        break;
                                }
                                return playerView;
                            }
                        };
                        wceVar.R0(objO0);
                    }
                    szr.b((Function1) objO0, null, null, wceVar, 0, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                o7l o7lVar = (o7l) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                o7lVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(o7lVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    boolean zJ2 = wceVar2.j(playerView);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new Function1() { // from class: qsi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                Context context = (Context) obj4;
                                switch (b2) {
                                    case 0:
                                        context.getClass();
                                        break;
                                    default:
                                        context.getClass();
                                        break;
                                }
                                return playerView;
                            }
                        };
                        wceVar2.R0(objO1);
                    }
                    szr.b((Function1) objO1, o7lVar, null, wceVar2, (iIntValue2 << 3) & SyslogConstants.LOG_ALERT, 4);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
