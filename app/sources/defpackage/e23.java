package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.memories.ShareMemoriesActivity;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e23 implements prj {
    public final mk1 a;
    public final hn b;
    public final Fragment c;
    public final b23 d;
    public final hz0 e;
    public final gif f;
    public final q0b g;
    public final jiu h;
    public final s7s i;
    public final da2 j;
    public final s9 k;
    public final q06 l;

    public e23(mk1 mk1Var, hn hnVar, Fragment fragment, b23 b23Var, hz0 hz0Var, gif gifVar, q0b q0bVar, jiu jiuVar, s7s s7sVar, da2 da2Var, s9 s9Var) {
        mk1Var.getClass();
        hnVar.getClass();
        fragment.getClass();
        b23Var.getClass();
        hz0Var.getClass();
        jiuVar.getClass();
        s7sVar.getClass();
        da2Var.getClass();
        s9Var.getClass();
        this.a = mk1Var;
        this.b = hnVar;
        this.c = fragment;
        this.d = b23Var;
        this.e = hz0Var;
        this.f = gifVar;
        this.g = q0bVar;
        this.h = jiuVar;
        this.i = s7sVar;
        this.j = da2Var;
        this.k = s9Var;
        y childFragmentManager = fragment.getChildFragmentManager();
        childFragmentManager.getClass();
        Context contextRequireContext = fragment.requireContext();
        contextRequireContext.getClass();
        this.l = new q06(contextRequireContext, childFragmentManager);
    }

    @Override // defpackage.prj
    public final void a(long j) {
        mk1 mk1Var = this.a;
        z13 z13Var = mk1Var instanceof z13 ? (z13) mk1Var : null;
        if (z13Var != null) {
            z13Var.G(wq60.P(j));
        }
    }

    @Override // defpackage.prj
    public final void b(MapIdentifier mapIdentifier, String str) {
        SaveToListItem saveToListItem;
        r020.b listItemType = t020.toListItemType(str);
        if (c23.a[listItemType.ordinal()] == 1) {
            Long trailRemoteId = mapIdentifier.getTrailRemoteId();
            saveToListItem = new SaveToListItem(trailRemoteId != null ? trailRemoteId.longValue() : 0L, listItemType.toDomain(), 0L, 12);
        } else {
            Long mapLocalId = mapIdentifier.getMapLocalId();
            long jLongValue = mapLocalId != null ? mapLocalId.longValue() : 0L;
            Long mapRemoteId = mapIdentifier.getMapRemoteId();
            saveToListItem = new SaveToListItem(mapRemoteId != null ? mapRemoteId.longValue() : 0L, listItemType.toDomain(), jLongValue, 8);
        }
        this.h.a(saveToListItem, nn1.H(this.c));
    }

    @Override // defpackage.prj
    public final void c(yrj yrjVar, boolean z, ae0 ae0Var) {
        vf3 vf3VarF0;
        ae0Var.getClass();
        long j = yrjVar.b;
        boolean zJ = hzg.J(Long.valueOf(j));
        b23 b23Var = this.d;
        if (zJ) {
            vf3VarF0 = ((sfk) b23Var).c0(j);
        } else {
            vf3VarF0 = ((sfk) b23Var).f0(yrjVar.a);
        }
        vnh vnhVarD0 = ln1.D0(new nhn(vf3VarF0.E(this.g).w(this.f), (byte) 3), "BaseActivityBaseFragmentMapCardActionHandler", null, null, new lr((Object) this, (Object) yrjVar, (Object) ae0Var, (byte) 7), 6);
        l8i viewLifecycleOwner = this.c.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ut3.l0(vnhVarD0, viewLifecycleOwner);
    }

    @Override // defpackage.prj
    public final void d(MapIdentifier mapIdentifier) {
        mapIdentifier.getClass();
        ln1.f0(szr.x(this.c), null, null, new d23(this, mapIdentifier, null), 3);
    }

    @Override // defpackage.prj
    public final void e(yrj yrjVar, Long l) {
        long j = yrjVar.a;
        jyk jykVar = jyk.ActivityCard;
        ((in) this.b).getClass();
        mk1 mk1Var = this.a;
        mk1Var.getClass();
        jykVar.getClass();
        int i = ShareMemoriesActivity.q;
        mk1Var.startActivity(b3j.E(mk1Var, j, l, jykVar));
    }

    @Override // defpackage.prj
    public final void g(yrj yrjVar) {
        ln1.f0(nn1.H(this.c), null, null, new gw(yrjVar, this, null, (byte) 8), 3);
    }
}
