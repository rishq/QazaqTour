package defpackage;

import com.mapbox.maps.TransitionOptions;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;
import io.ktor.http.ContentType;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bjk extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ p2x i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bjk(p2x p2xVar, byte b) {
        super(1);
        this.h = b;
        this.i = p2xVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        p2x p2xVar = this.i;
        switch (b) {
            case 0:
                wgg wggVar = (wgg) obj;
                wggVar.getClass();
                n2x n2xVar = (n2x) ((nqw) p2xVar.g).getValue();
                uhl uhlVar = n2xVar.g;
                uhl uhlVar2 = n2xVar.w;
                uhl uhlVar3 = n2xVar.v;
                uhl uhlVar4 = n2xVar.u;
                uhl uhlVar5 = n2xVar.t;
                uhl uhlVar6 = n2xVar.s;
                uhl uhlVar7 = n2xVar.r;
                uhl uhlVar8 = n2xVar.q;
                uhl uhlVar9 = n2xVar.p;
                uhl uhlVar10 = n2xVar.o;
                uhl uhlVar11 = n2xVar.n;
                uhl uhlVar12 = n2xVar.m;
                uhl uhlVar13 = n2xVar.l;
                uhl uhlVar14 = n2xVar.k;
                uhl uhlVar15 = n2xVar.j;
                uhl uhlVar16 = n2xVar.i;
                uhl uhlVar17 = n2xVar.h;
                uhl uhlVar18 = n2xVar.b;
                uhl uhlVar19 = n2xVar.a;
                uhl uhlVar20 = n2xVar.d;
                uhl uhlVar21 = n2xVar.c;
                uhl uhlVar22 = n2xVar.f;
                uhl uhlVar23 = n2xVar.e;
                xpy xpyVar = (xpy) ((nqw) uhlVar).getValue();
                xpyVar.getClass();
                if (xpyVar != xpy.b) {
                    wggVar.a("theme", ((xpy) ((nqw) n2xVar.g).getValue()).a);
                }
                h9i h9iVar = (h9i) ((nqw) uhlVar23).getValue();
                h9iVar.getClass();
                if (h9iVar != h9i.b) {
                    wggVar.a("lightPreset", ((h9i) ((nqw) uhlVar23).getValue()).a);
                }
                if (((jdx) ((nqw) uhlVar22).getValue()).a()) {
                    wggVar.a(ContentType.Font.TYPE, ((jdx) ((nqw) uhlVar22).getValue()).a);
                }
                if (((lg3) ((nqw) uhlVar21).getValue()).a()) {
                    wggVar.a("showPointOfInterestLabels", ((lg3) ((nqw) uhlVar21).getValue()).a);
                }
                if (((lg3) ((nqw) uhlVar20).getValue()).a()) {
                    wggVar.a("showTransitLabels", ((lg3) ((nqw) uhlVar20).getValue()).a);
                }
                if (((lg3) ((nqw) uhlVar19).getValue()).a()) {
                    wggVar.a("showPlaceLabels", ((lg3) ((nqw) uhlVar19).getValue()).a);
                }
                if (((lg3) ((nqw) uhlVar18).getValue()).a()) {
                    wggVar.a("showRoadLabels", ((lg3) ((nqw) uhlVar18).getValue()).a);
                }
                if (((lg3) ((nqw) uhlVar17).getValue()).a()) {
                    wggVar.a("showPedestrianRoads", ((lg3) ((nqw) uhlVar17).getValue()).a);
                }
                if (((lg3) ((nqw) uhlVar16).getValue()).a()) {
                    wggVar.a("show3dObjects", ((lg3) ((nqw) uhlVar16).getValue()).a);
                }
                ry2 ry2Var = (ry2) ((nqw) uhlVar15).getValue();
                ry2Var.getClass();
                if (ry2Var != ry2.b) {
                    wggVar.a("backgroundPointOfInterestLabels", ((ry2) ((nqw) uhlVar15).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar14).getValue()).a()) {
                    wggVar.a("colorAdminBoundaries", ((s05) ((nqw) uhlVar14).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar13).getValue()).a()) {
                    wggVar.a("colorBuildingHighlight", ((s05) ((nqw) uhlVar13).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar12).getValue()).a()) {
                    wggVar.a("colorBuildings", ((s05) ((nqw) uhlVar12).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar11).getValue()).a()) {
                    wggVar.a("colorBuildingSelect", ((s05) ((nqw) uhlVar11).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar10).getValue()).a()) {
                    wggVar.a("colorCommercial", ((s05) ((nqw) uhlVar10).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar9).getValue()).a()) {
                    wggVar.a("colorEducation", ((s05) ((nqw) uhlVar9).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar8).getValue()).a()) {
                    wggVar.a("colorGreenspace", ((s05) ((nqw) uhlVar8).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar7).getValue()).a()) {
                    wggVar.a("colorIndustrial", ((s05) ((nqw) uhlVar7).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar6).getValue()).a()) {
                    wggVar.a("colorLand", ((s05) ((nqw) uhlVar6).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar5).getValue()).a()) {
                    wggVar.a("colorMedical", ((s05) ((nqw) uhlVar5).getValue()).a);
                }
                a05 a05Var = (a05) ((nqw) uhlVar4).getValue();
                a05Var.getClass();
                if (a05Var != a05.b) {
                    wggVar.a("colorModePointOfInterestLabels", ((a05) ((nqw) uhlVar4).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar3).getValue()).a()) {
                    wggVar.a("colorMotorways", ((s05) ((nqw) uhlVar3).getValue()).a);
                }
                if (((s05) ((nqw) uhlVar2).getValue()).a()) {
                    wggVar.a("colorPlaceLabelHighlight", ((s05) ((nqw) uhlVar2).getValue()).a);
                }
                if (((s05) ((nqw) n2xVar.x).getValue()).a()) {
                    wggVar.a("colorPlaceLabels", ((s05) ((nqw) n2xVar.x).getValue()).a);
                }
                if (((s05) ((nqw) n2xVar.y).getValue()).a()) {
                    wggVar.a("colorPlaceLabelSelect", ((s05) ((nqw) n2xVar.y).getValue()).a);
                }
                if (((s05) ((nqw) n2xVar.z).getValue()).a()) {
                    wggVar.a("colorPointOfInterestLabels", ((s05) ((nqw) n2xVar.z).getValue()).a);
                }
                if (((s05) ((nqw) n2xVar.A).getValue()).a()) {
                    wggVar.a("colorRoadLabels", ((s05) ((nqw) n2xVar.A).getValue()).a);
                }
                if (((s05) ((nqw) n2xVar.B).getValue()).a()) {
                    wggVar.a("colorRoads", ((s05) ((nqw) n2xVar.B).getValue()).a);
                }
                if (((s05) ((nqw) n2xVar.C).getValue()).a()) {
                    wggVar.a("colorTrunks", ((s05) ((nqw) n2xVar.C).getValue()).a);
                }
                if (((s05) ((nqw) n2xVar.D).getValue()).a()) {
                    wggVar.a("colorWater", ((s05) ((nqw) n2xVar.D).getValue()).a);
                }
                if (((rl9) ((nqw) n2xVar.E).getValue()).a()) {
                    wggVar.a("densityPointOfInterestLabels", ((rl9) ((nqw) n2xVar.E).getValue()).a);
                }
                if (((jdx) ((nqw) n2xVar.F).getValue()).a()) {
                    wggVar.a("fuelingStationModePointOfInterestLabels", ((jdx) ((nqw) n2xVar.F).getValue()).a);
                }
                if (((rl9) ((nqw) n2xVar.G).getValue()).a()) {
                    wggVar.a("roadsBrightness", ((rl9) ((nqw) n2xVar.G).getValue()).a);
                }
                if (((lg3) ((nqw) n2xVar.H).getValue()).a()) {
                    wggVar.a("show3dBuildings", ((lg3) ((nqw) n2xVar.H).getValue()).a);
                }
                if (((lg3) ((nqw) n2xVar.I).getValue()).a()) {
                    wggVar.a("show3dFacades", ((lg3) ((nqw) n2xVar.I).getValue()).a);
                }
                if (((lg3) ((nqw) n2xVar.J).getValue()).a()) {
                    wggVar.a("show3dLandmarks", ((lg3) ((nqw) n2xVar.J).getValue()).a);
                }
                if (((lg3) ((nqw) n2xVar.K).getValue()).a()) {
                    wggVar.a("show3dTrees", ((lg3) ((nqw) n2xVar.K).getValue()).a);
                }
                if (((lg3) ((nqw) n2xVar.L).getValue()).a()) {
                    wggVar.a("showAdminBoundaries", ((lg3) ((nqw) n2xVar.L).getValue()).a);
                }
                if (((lg3) ((nqw) n2xVar.M).getValue()).a()) {
                    wggVar.a("showLandmarkIconLabels", ((lg3) ((nqw) n2xVar.M).getValue()).a);
                }
                if (((lg3) ((nqw) n2xVar.N).getValue()).a()) {
                    wggVar.a("showLandmarkIcons", ((lg3) ((nqw) n2xVar.N).getValue()).a);
                }
                if (((jdx) ((nqw) n2xVar.O).getValue()).a()) {
                    wggVar.a("theme-data", ((jdx) ((nqw) n2xVar.O).getValue()).a);
                }
                return Unit.a;
            case 1:
                bfx bfxVar = (bfx) obj;
                bfxVar.getClass();
                bjk bjkVar = new bjk(p2xVar, (byte) 0);
                Map map = bfxVar.a;
                if (map.containsKey(TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID)) {
                    k530.l("Configs for Import ID [basemap] already set.");
                    return null;
                }
                wgg wggVar2 = new wgg();
                bjkVar.invoke(wggVar2);
                map.put(TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID, wggVar2);
                return Unit.a;
            default:
                pfx pfxVar = (pfx) obj;
                pfxVar.getClass();
                bjk bjkVar2 = new bjk(p2xVar, (byte) 1);
                bfx bfxVar2 = new bfx();
                bjkVar2.invoke(bfxVar2);
                ((nqw) pfxVar.a).setValue(bfxVar2);
                yir yirVar = (yir) ((nqw) p2xVar.a).getValue();
                yirVar.getClass();
                ((nqw) pfxVar.c).setValue(yirVar);
                q82 q82Var = (q82) ((nqw) p2xVar.b).getValue();
                q82Var.getClass();
                ((nqw) pfxVar.d).setValue(q82Var);
                khy khyVar = (khy) ((nqw) p2xVar.c).getValue();
                khyVar.getClass();
                ((nqw) pfxVar.g).setValue(khyVar);
                i9i i9iVar = (i9i) ((nqw) p2xVar.d).getValue();
                i9iVar.getClass();
                ((nqw) pfxVar.h).setValue(i9iVar);
                TransitionOptions transitionOptions = (TransitionOptions) ((nqw) p2xVar.e).getValue();
                transitionOptions.getClass();
                ((nqw) pfxVar.i).setValue(transitionOptions);
                return Unit.a;
        }
    }
}
