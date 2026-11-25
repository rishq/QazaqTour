package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qtb {
    public final Function1 a;
    public final Function0 b;
    public final Function0 c;
    public final Function0 d;
    public final Function1 e;
    public final Function0 f;
    public final Function1 g;
    public final Function1 h;

    public qtb(Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function1 function4, Function0 function5, Function1 function6, Function1 function7) {
        this.a = function1;
        this.b = function0;
        this.c = function2;
        this.d = function3;
        this.e = function4;
        this.f = function5;
        this.g = function6;
        this.h = function7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qtb)) {
            return false;
        }
        qtb qtbVar = (qtb) obj;
        return this.a.equals(qtbVar.a) && this.b.equals(qtbVar.b) && this.c.equals(qtbVar.c) && this.d.equals(qtbVar.d) && this.e.equals(qtbVar.e) && this.f.equals(qtbVar.f) && this.g.equals(qtbVar.g) && this.h.equals(qtbVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExploreSheetBodyCallbacks(onAppliedFilterChipClearClick=" + this.a + ", onClearAllFilters=" + this.b + ", onClearFocusState=" + this.c + ", onClickResultsLoadingHeader=" + this.d + ", onScrollPositionChange=" + this.e + ", onInfoButtonClick=" + this.f + ", onWaypointContentHeightMeasure=" + this.g + ", onTripAssistantBannerClick=" + this.h + ")";
    }
}
