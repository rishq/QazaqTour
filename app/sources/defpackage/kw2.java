package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kw2 {
    public final String a;
    public final int b;
    public Filter c = new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
    public List d = y9a.b;
    public boolean e = true;
    public final byte f = 3;

    public kw2(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        j(Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, a.c(vzcVar.b()), null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33553919, null));
        return this.c;
    }

    public Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, y9a.b, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33553919, null);
    }

    public Object c(Filter filter, yk6 yk6Var) {
        this.c = filter;
        this.d = d();
        return this;
    }

    public List d() {
        return iz4.j(new zh(an.Hiking.getId(), R.string.hiking), new zh(an.Walking.getId(), R.string.walking), new zh(an.TrailRunning.getId(), R.string.trail_running), new zh(an.Running.getId(), R.string.running), new zh(an.MountainBiking.getId(), R.string.mountain_biking), new zh(an.RoadBiking.getId(), R.string.road_biking), new zh(an.OffRoadDriving.getId(), R.string.off_road_driving), new zh(an.ScenicDriving.getId(), R.string.scenic_driving), new zh(an.Backpacking.getId(), R.string.backpacking), new zh(an.Camping.getId(), R.string.camping), new zh(an.BikeTouring.getId(), R.string.bike_touring), new zh(an.Snowshoeing.getId(), R.string.snowshoeing), new zh(an.CrossCountrySkiing.getId(), R.string.cross_country_skiing), new zh(an.Skiing.getId(), R.string.skiing), new zh(an.PaddleSports.getId(), R.string.paddle_sports), new zh(an.Fishing.getId(), R.string.fishing), new zh(an.HorsebackRiding.getId(), R.string.horseback_riding), new zh(an.Birding.getId(), R.string.birding), new zh(an.RockClimbing.getId(), R.string.rock_climbing), new zh(an.ViaFerrata.getId(), R.string.via_ferrata));
    }

    public final ArrayList e() {
        List list = this.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((vzc) obj).c(this.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kw2)) {
            return false;
        }
        kw2 kw2Var = (kw2) obj;
        return Intrinsics.f(kw2Var.d, this.d) && kw2Var.e().equals(e());
    }

    public boolean f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    public qzc h() {
        return qzc.SINGLE_SELECT;
    }

    public final int hashCode() {
        return e().hashCode() + (this.d.hashCode() * 31);
    }

    public g1d i() {
        return g1d.ACTIVITY;
    }

    public final void j(Filter filter) {
        filter.getClass();
        this.c = filter;
    }
}
