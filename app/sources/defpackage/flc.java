package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class flc {
    public final mnc a;
    public final io6 b;
    public final eyv c;
    public final ojc d;

    public flc(mnc mncVar, Resources resources, z85 z85Var, io6 io6Var, eyv eyvVar) {
        mncVar.getClass();
        resources.getClass();
        z85Var.getClass();
        io6Var.getClass();
        eyvVar.getClass();
        this.a = mncVar;
        this.b = io6Var;
        this.c = eyvVar;
        this.d = new ojc(mncVar, resources, z85Var, io6Var, eyvVar);
    }

    public final u7f a(xpc xpcVar, int i, a aVar, d7o d7oVar, k4o k4oVar) {
        ojc ojcVar = this.d;
        mnc mncVar = ojcVar.a;
        xpcVar.getClass();
        if (xpcVar instanceof xoc) {
            ArrayList arrayList = ((xoc) xpcVar).c;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(a((xpc) it.next(), i, aVar, d7oVar, k4oVar));
            }
            b8v b8vVar = new b8v();
            b8vVar.l(arrayList2);
            return b8vVar;
        }
        if (xpcVar instanceof wpc) {
            return new ay10((wpc) xpcVar, ojcVar.a, ojcVar.b, i, aVar, d7oVar, k4oVar);
        }
        if (xpcVar instanceof qpc) {
            boolean zA = this.c.a();
            ki6 ki6Var = ((qpc) xpcVar).c;
            int i2 = of.t;
            return chg.G(ki6Var.a, new ulc(mncVar.s, mncVar.i, i, aVar, mncVar.t, mncVar.p), mncVar.d, mncVar.a(), null, null, new ea4(R.dimen.space_16, 0, 2), new n0g(aVar, mncVar.p, mncVar.i, i, szr.x(mncVar.a()), ojcVar.d), i == 0 && !zA, ojcVar.e, 48);
        }
        if (xpcVar instanceof dpc) {
            return new pkc((dpc) xpcVar, i, mncVar.b(i, aVar), mncVar.a(), new n0g(aVar, mncVar.p, mncVar.i, i, szr.x(mncVar.a()), ojcVar.d));
        }
        if (xpcVar instanceof opc) {
            opc opcVar = (opc) xpcVar;
            return new moc(opcVar.b, opcVar, mncVar.b(i, aVar), new ulc(mncVar.s, mncVar.i, i, aVar, mncVar.t, mncVar.p), mncVar.a());
        }
        if (xpcVar instanceof apc) {
            apc apcVar = (apc) xpcVar;
            return new moc(apcVar.b, apcVar, mncVar.b(i, aVar), new ulc(mncVar.s, mncVar.i, i, aVar, mncVar.t, mncVar.p), mncVar.a());
        }
        boolean z = xpcVar instanceof ipc;
        mnc mncVar2 = this.a;
        if (z) {
            ipc ipcVar = (ipc) xpcVar;
            l8i l8iVarA = mncVar2.a();
            l8iVarA.getClass();
            io6 io6Var = this.b;
            io6Var.getClass();
            return ipcVar.c.size() == 1 ? new nfw(i, ipcVar, mncVar, aVar) : new u6q(i, ipcVar, ojcVar.a, aVar, l8iVarA, i, io6Var);
        }
        if (xpcVar instanceof npc) {
            npc npcVar = (npc) xpcVar;
            return new pqt(npcVar, mncVar, npcVar.b);
        }
        if (xpcVar instanceof cpc) {
            cpc cpcVar = (cpc) xpcVar;
            return new jpd(cpcVar.b, cpcVar, ojcVar.a, aVar, i, new ijb(0, mncVar.r, lnc.class, "navigateToConnections", "navigateToConnections()V", 0, (byte) 24));
        }
        if (xpcVar instanceof lpc) {
            lpc lpcVar = (lpc) xpcVar;
            return new xzr(lpcVar.b, lpcVar, ojcVar.a, aVar, i);
        }
        if (xpcVar instanceof fpc) {
            fpc fpcVar = (fpc) xpcVar;
            z85 z85Var = ojcVar.c;
            long j = fpcVar.a;
            CommunityFeedConfiguration communityFeedConfiguration = mncVar.q;
            if (communityFeedConfiguration != null) {
                if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Local) {
                    return new o4j(j, mncVar);
                }
                if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Timeline) {
                    return new w3n(j, mncVar, fpcVar);
                }
                if (communityFeedConfiguration instanceof CommunityFeedConfiguration.MyFeed) {
                    return new sjl(mncVar, false, z85Var);
                }
                if (communityFeedConfiguration instanceof CommunityFeedConfiguration.ProfileFeed) {
                    return ((CommunityFeedConfiguration.ProfileFeed) communityFeedConfiguration).c ? new sjl(mncVar, true, z85Var) : new v8q(mncVar, z85Var);
                }
                if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Single) {
                    return new hc10(mncVar.o, new ijb(0, mncVar.c, pic.class, "onRefresh", "onRefresh()V", 0, (byte) 22), mncVar.a(), false, ojcVar.c);
                }
            }
            k530.a();
            return null;
        }
        if (xpcVar instanceof rpc) {
            rpc rpcVar = (rpc) xpcVar;
            return new u2x(rpcVar.b, rpcVar, mncVar);
        }
        if (xpcVar instanceof woc) {
            woc wocVar = (woc) xpcVar;
            return new yt(wocVar.b, wocVar, mncVar);
        }
        if (xpcVar instanceof zoc) {
            zoc zocVar = (zoc) xpcVar;
            mncVar2.getClass();
            return new zlc(zocVar.b, zocVar, mncVar2.a(), mncVar2.h, aVar, i, mncVar2.i, mncVar2.p);
        }
        if (xpcVar instanceof epc) {
            mncVar2.getClass();
            return new u3n(mncVar2.o, new ijb(0, mncVar2.c, pic.class, "onRefresh", "onRefresh()V", 0, (byte) 21), mncVar2.a(), mncVar2.q instanceof CommunityFeedConfiguration.ProfileFeed, ojcVar.c);
        }
        if (xpcVar instanceof ppc) {
            mncVar2.getClass();
            return new dhu(mncVar2.o, new ijb(0, mncVar2.c, pic.class, "onRefresh", "onRefresh()V", 0, (byte) 23), mncVar2.a(), mncVar2.q instanceof CommunityFeedConfiguration.ProfileFeed, ojcVar.c);
        }
        if (xpcVar instanceof spc) {
            spc spcVar = (spc) xpcVar;
            mncVar2.getClass();
            return new khx(spcVar, mncVar2, aVar, i, spcVar.b);
        }
        if (xpcVar instanceof upc) {
            mncVar2.getClass();
            return new hc10(mncVar2.o, new ijb(0, mncVar2.c, pic.class, "onRefresh", "onRefresh()V", 0, (byte) 20), mncVar2.a(), mncVar2.q instanceof CommunityFeedConfiguration.ProfileFeed, ojcVar.c);
        }
        if (xpcVar instanceof vpc) {
            return new b36();
        }
        if (xpcVar instanceof mpc) {
            mpc mpcVar = (mpc) xpcVar;
            return new r5s(mpcVar.b, mpcVar.c, mncVar);
        }
        if (xpcVar instanceof bpc) {
            return new q85(new kjc(R.dimen.space_32, ((bpc) xpcVar).b, R.dimen.space_32, 14));
        }
        k530.a();
        return null;
    }
}
