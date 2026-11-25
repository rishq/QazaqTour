package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zmk extends ddw {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ zmk(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((gnk) obj2).c(new ae5(hfwVar, (bis) obj, (byte) 2));
                break;
            case 1:
                ((ank) obj2).c(new umk(hfwVar, (a.d) obj, (byte) 5));
                break;
            case 2:
                ((xd5) obj).i(new ae5(hfwVar, (rew) obj2, (byte) 4));
                break;
            case 3:
                ((bfw) obj2).j(new zxm(this, hfwVar));
                break;
            case 4:
                ((bfw) obj2).j(new ae5(hfwVar, (k8c) obj, (byte) 6));
                break;
            case 5:
                n0b n0bVar = new n0b(hfwVar);
                hfwVar.c(n0bVar);
                jj9.replace(n0bVar.d, ((qvu) obj).d(n0bVar, 2000L, TimeUnit.MILLISECONDS));
                ((ddw) obj2).j(n0bVar);
                break;
            default:
                lgw[] lgwVarArr = new lgw[8];
                try {
                    int i = 0;
                    for (lgw lgwVar : (ArrayList) obj2) {
                        if (lgwVar == null) {
                            v9a.error(new NullPointerException("One of the sources is null"), hfwVar);
                        } else {
                            if (i == lgwVarArr.length) {
                                lgwVarArr = (lgw[]) Arrays.copyOf(lgwVarArr, (i >> 2) + i);
                            }
                            int i2 = i + 1;
                            lgwVarArr[i] = lgwVar;
                            i = i2;
                        }
                        break;
                    }
                    if (i == 0) {
                        v9a.error(new NoSuchElementException(), hfwVar);
                    } else if (i == 1) {
                        ((ddw) lgwVarArr[0]).j(new fzq(hfwVar, new yuf(this, (byte) 20), (byte) 21));
                    } else {
                        tgw tgwVar = new tgw(hfwVar, i, (mqe) obj);
                        hfwVar.c(tgwVar);
                        for (int i3 = 0; i3 < i && !tgwVar.isDisposed(); i3++) {
                            ((ddw) lgwVarArr[i3]).j(tgwVar.d[i3]);
                        }
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    v9a.error(th, hfwVar);
                }
                break;
        }
    }
}
