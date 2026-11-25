package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l5k {
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    public final void a(o7l o7lVar, aso asoVar, zy zyVar, rk5 rk5Var, int i, int i2) {
        int i3;
        aso asoVar2;
        int i4;
        l7l l7lVar;
        aso csoVar;
        aso asoVar3;
        zy zyVar2;
        o7l o7lVar2;
        f6s f6sVarE;
        int i5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1677921706);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & SyslogConstants.LOG_ALERT) == 0) {
                asoVar2 = asoVar;
                i3 |= wceVar.h(asoVar2) ? 32 : 16;
            }
            i4 = i3 | 384;
            if ((i & 7168) == 0) {
                if (wceVar.h(this)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i4 & 5851) == 1170 || !wceVar.W()) {
                l7lVar = l7l.b;
                if (i6 != 0) {
                    o7lVar = l7lVar;
                }
                if (i7 != 0) {
                    csoVar = new cso(4.0f, 4.0f, 4.0f, 4.0f);
                } else {
                    csoVar = asoVar2;
                }
                ka3 ka3Var = jy9.i;
                oo3.h(cn3.o0(2131232456, wceVar, 0), "Mapbox Logo", fk3.a.a(ut3.E0(l7lVar, csoVar).d(o7lVar), ka3Var), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                asoVar3 = csoVar;
                zyVar2 = ka3Var;
            } else {
                wceVar.w0();
                zyVar2 = zyVar;
                asoVar3 = asoVar2;
            }
            o7lVar2 = o7lVar;
            f6sVarE = wceVar.E();
            if (f6sVarE == null) {
                return;
            }
            f6sVarE.d = new m81((byte) 1, i, i2, this, o7lVar2, asoVar3, zyVar2);
        }
        i3 |= 48;
        asoVar2 = asoVar;
        i4 = i3 | 384;
        if ((i & 7168) == 0) {
            if (wceVar.h(this)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i4 & 5851) == 1170) {
            l7lVar = l7l.b;
            if (i6 != 0) {
                o7lVar = l7lVar;
            }
            if (i7 != 0) {
                csoVar = new cso(4.0f, 4.0f, 4.0f, 4.0f);
            } else {
                csoVar = asoVar2;
            }
            ka3 ka3Var2 = jy9.i;
            oo3.h(cn3.o0(2131232456, wceVar, 0), "Mapbox Logo", fk3.a.a(ut3.E0(l7lVar, csoVar).d(o7lVar), ka3Var2), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
            asoVar3 = csoVar;
            zyVar2 = ka3Var2;
        } else {
            l7lVar = l7l.b;
            if (i6 != 0) {
                o7lVar = l7lVar;
            }
            if (i7 != 0) {
                csoVar = new cso(4.0f, 4.0f, 4.0f, 4.0f);
            } else {
                csoVar = asoVar2;
            }
            ka3 ka3Var3 = jy9.i;
            oo3.h(cn3.o0(2131232456, wceVar, 0), "Mapbox Logo", fk3.a.a(ut3.E0(l7lVar, csoVar).d(o7lVar), ka3Var3), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
            asoVar3 = csoVar;
            zyVar2 = ka3Var3;
        }
        o7lVar2 = o7lVar;
        f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new m81((byte) 1, i, i2, this, o7lVar2, asoVar3, zyVar2);
    }
}
