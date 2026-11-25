package com.qazaqtour.qazaqtour.ui.explore;

import defpackage.k530;
import defpackage.klz;
import defpackage.llz;
import defpackage.mlz;
import defpackage.olz;
import defpackage.plz;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final plz a(TrailDetailsActivity.Action action) {
        if (action instanceof TrailDetailsActivity.Action.FromEntity) {
            TrailDetailsActivity.Action.FromEntity fromEntity = (TrailDetailsActivity.Action.FromEntity) action;
            return new klz(fromEntity.b, fromEntity.c);
        }
        if (action instanceof TrailDetailsActivity$Action$FromWeb$OpenTrail) {
            TrailDetailsActivity$Action$FromWeb$OpenTrail trailDetailsActivity$Action$FromWeb$OpenTrail = (TrailDetailsActivity$Action$FromWeb$OpenTrail) action;
            return new llz(trailDetailsActivity$Action$FromWeb$OpenTrail.b, trailDetailsActivity$Action$FromWeb$OpenTrail.c);
        }
        if (action instanceof TrailDetailsActivity$Action$FromWeb$StartDownload) {
            TrailDetailsActivity$Action$FromWeb$StartDownload trailDetailsActivity$Action$FromWeb$StartDownload = (TrailDetailsActivity$Action$FromWeb$StartDownload) action;
            return new mlz(trailDetailsActivity$Action$FromWeb$StartDownload.b, trailDetailsActivity$Action$FromWeb$StartDownload.c);
        }
        if (action.equals(TrailDetailsActivity.Action.StartDownload.b)) {
            return olz.a;
        }
        k530.a();
        return null;
    }

    public static final TrailDetailsActivity.Action b(plz plzVar) {
        plzVar.getClass();
        if (plzVar instanceof klz) {
            klz klzVar = (klz) plzVar;
            return new TrailDetailsActivity.Action.FromEntity(klzVar.a, klzVar.b);
        }
        if (plzVar instanceof llz) {
            llz llzVar = (llz) plzVar;
            return new TrailDetailsActivity$Action$FromWeb$OpenTrail(llzVar.a, llzVar.b);
        }
        if (plzVar instanceof mlz) {
            mlz mlzVar = (mlz) plzVar;
            return new TrailDetailsActivity$Action$FromWeb$StartDownload(mlzVar.a, mlzVar.b);
        }
        if (Intrinsics.f(plzVar, olz.a)) {
            return TrailDetailsActivity.Action.StartDownload.b;
        }
        k530.a();
        return null;
    }
}
