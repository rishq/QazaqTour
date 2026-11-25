package defpackage;

import android.graphics.Bitmap;
import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import com.mapbox.common.MapboxServices;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.CharsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xi4 implements Function1 {
    public final /* synthetic */ byte b;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                return Integer.valueOf(CharsKt.DefaultHttpMethods$lambda$0((HttpMethod) obj));
            case 1:
                return Unit.a;
            case 2:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.q;
                Unit unit = Unit.a;
                mivVar.d(livVar, unit);
                return unit;
            case 3:
                x1a x1aVar = (x1a) obj;
                x1aVar.getClass();
                return x1aVar.getPillColor();
            case 4:
                ((miv) obj).getClass();
                return Unit.a;
            case 5:
                ((dvh) obj).getClass();
                return Unit.a;
            case 6:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, p9q.a, 3);
                for (int i = 0; i < 3; i++) {
                    m0i.e(m0iVar, null, null, p9q.b, 3);
                }
                return Unit.a;
            case 7:
                cyx cyxVar = (cyx) obj;
                cyxVar.getClass();
                ((nqw) cyxVar.R0).setValue(new ujj(8L));
                ((nqw) cyxVar.S0).setValue(new ujj(11L));
                return Unit.a;
            case 8:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                jg3.l(p9d.TrailStatus, y4cVar, "Closed");
                return Unit.a;
            case 9:
                y4c y4cVar2 = (y4c) obj;
                y4cVar2.getClass();
                jg3.l(p9d.TrailStatus, y4cVar2, "Completed");
                return Unit.a;
            case 10:
                y4c y4cVar3 = (y4c) obj;
                y4cVar3.getClass();
                jg3.l(p9d.TrailStatus, y4cVar3, "Saved");
                return Unit.a;
            case 11:
                y4c y4cVar4 = (y4c) obj;
                y4cVar4.getClass();
                y4cVar4.e(p9d.Viewed.getKey());
                y4cVar4.j(true);
                return Unit.a;
            case 12:
                ((Bitmap) obj).getClass();
                return Unit.a;
            case 13:
                long jLongValue = ((Long) obj).longValue();
                f25.Companion.getClass();
                bxr bxrVar = cxr.b;
                int length = f25.values().length;
                bxrVar.getClass();
                return new g25(jLongValue, f25.values()[cxr.c.f(0, length)]);
            case 14:
                return new plc(((Long) obj).longValue());
            case 15:
                Integer num = (Integer) obj;
                num.intValue();
                s2l s2lVar = CommunityFeedPagesFragment.B;
                return num;
            case 16:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return Boolean.valueOf(!bool.booleanValue());
            case 17:
                ((aj8) obj).getClass();
                List listX = w52.X(new mj8[]{new cj8("myPosts")});
                listX.getClass();
                return new wi8(listX);
            case 18:
                ((aj8) obj).getClass();
                List listX2 = w52.X(new mj8[]{new cj8("screen"), new cj8("community"), new cj8("local"), new cj8(MapboxServices.SEARCH)});
                listX2.getClass();
                return new vi8(listX2);
            case 19:
                ((aj8) obj).getClass();
                List listX3 = w52.X(new mj8[]{new cj8("community"), new cj8("local"), new cj8(MapboxServices.SEARCH)});
                listX3.getClass();
                return new wi8(listX3);
            case 20:
                ((aj8) obj).getClass();
                List listX4 = w52.X(new mj8[]{new cj8("screen"), new cj8("community"), new cj8("myPosts"), new ej8("postId")});
                listX4.getClass();
                return new vi8(listX4);
            case 21:
                ((aj8) obj).getClass();
                List listX5 = w52.X(new mj8[]{new cj8("community"), new cj8("myPosts"), new ej8("postId")});
                listX5.getClass();
                return new wi8(listX5);
            case 22:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "screen"), new cj8("community"), gb5.f());
                zi8Var.c(new cj8("screen"), new cj8("community"));
                zi8Var.c(new cj8("screen"), new cj8("community"), new cj8("local"), new cj8(MapboxServices.SEARCH));
                zi8Var.d(new cj8("community"), gb5.f());
                zi8Var.d(new cj8("community"));
                zi8Var.b(gb5.e);
                zi8Var.b(gb5.f);
                zi8Var.b(gb5.g);
                zi8Var.b(gb5.h);
                zi8Var.b(gb5.i);
                return Unit.a;
            case 23:
                y4c y4cVar5 = (y4c) obj;
                y4cVar5.getClass();
                ArrayList arrayList = y4cVar5.b;
                y4c y4cVar6 = new y4c("get");
                y4cVar6.h("category_uid");
                Unit unit2 = Unit.a;
                arrayList.add(y4cVar6.c());
                y4cVar5.h(g50.OVERNIGHT_SPOT.getUid());
                b5c b5cVar = vb5.a;
                y4cVar5.h(vb5.a(uu20.OvernightSpot));
                y4cVar5.h(g50.WATER.getUid());
                y4cVar5.h(vb5.a(uu20.Water));
                y4cVar5.h(g50.NAVIGATION.getUid());
                y4cVar5.h(vb5.a(uu20.Navigation));
                y4cVar5.h(g50.LANDMARK.getUid());
                y4cVar5.h(vb5.a(uu20.Landmark));
                y4cVar5.h(g50.EVENT_MARKER.getUid());
                y4cVar5.h(vb5.a(uu20.EventMarker));
                y4cVar5.h(g50.OTHER.getUid());
                uu20 uu20Var = uu20.Other;
                y4cVar5.h(vb5.a(uu20Var));
                y4cVar5.h(vb5.a(uu20Var));
                return Unit.a;
            case 24:
                y4c y4cVar7 = (y4c) obj;
                y4cVar7.getClass();
                ArrayList arrayList2 = y4cVar7.b;
                y4c y4cVar8 = new y4c("feature-state");
                y4cVar8.h("highlighted");
                Unit unit3 = Unit.a;
                arrayList2.add(y4cVar8.c());
                y4cVar7.j(false);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                y4c y4cVar9 = (y4c) obj;
                y4cVar9.getClass();
                ArrayList arrayList3 = y4cVar9.b;
                y4c y4cVar10 = new y4c("feature-state");
                y4cVar10.h("highlighted");
                Unit unit4 = Unit.a;
                arrayList3.add(y4cVar10.c());
                y4cVar9.j(false);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                y4c y4cVar11 = (y4c) obj;
                y4cVar11.getClass();
                ArrayList arrayList4 = y4cVar11.b;
                y4c y4cVar12 = new y4c("coalesce");
                y4c y4cVar13 = new y4c("get");
                y4cVar13.h("name");
                Unit unit5 = Unit.a;
                y4cVar12.b.add(y4cVar13.c());
                y4cVar12.h("");
                Unit unit6 = Unit.a;
                arrayList4.add(y4cVar12.c());
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                d220 d220Var = (d220) obj;
                d220Var.getClass();
                return ug6.a(d220Var.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj).getClass();
                return Unit.a;
            default:
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0i.g(m0iVar2, 25, null, yqk.k, 6);
                return Unit.a;
        }
    }

    public /* synthetic */ xi4(byte b) {
        this.b = b;
    }
}
