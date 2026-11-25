package com.alltrails.shared.tooltips.domain;

import defpackage.bge;
import defpackage.ceh;
import defpackage.ed5;
import defpackage.ggz;
import defpackage.ife;
import defpackage.iz4;
import defpackage.ln1;
import defpackage.mee;
import defpackage.nfe;
import defpackage.ofe;
import defpackage.oz4;
import defpackage.ree;
import defpackage.s5z;
import defpackage.tee;
import defpackage.tos;
import defpackage.wra;
import defpackage.y4z;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u001b2\u00020\u0001:\r\u001c\u001d\u001e\u001f !\"#$%&'\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\n()*+,-./01¨\u00062"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip;", "", "Lbge;", ggz.FEATURE, "Lbge;", "getFeature", "()Lbge;", "", "deeplinkKey", "Ljava/lang/String;", "getDeeplinkKey", "()Ljava/lang/String;", "Ly4z;", "screen", "Ly4z;", "getScreen", "()Ly4z;", "Ls5z;", "visibility", "Ls5z;", "getVisibility", "()Ls5z;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "completionTrigger", "Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "getCompletionTrigger", "()Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "Companion", "TooltipSequence", "CompletionTrigger", "Explore", "ExploreList", "TrailDetail", "Navigator", "ObservationsCamera", "RouteUpload", "ForYou", "Activity", "Saved", "RecordingDetail", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Activity;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$ExploreList;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$ForYou;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$ObservationsCamera;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$RecordingDetail;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$RouteUpload;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Saved;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class Tooltip {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CompletionTrigger completionTrigger;
    private final String deeplinkKey;
    private final bge feature;
    private final y4z screen;
    private final s5z visibility;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "", "<init>", "(Ljava/lang/String;I)V", "Viewed", "Dismissed", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum CompletionTrigger {
        Viewed,
        Dismissed;

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        public static wra getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$ObservationsCamera;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ObservationsCamera extends Tooltip {
        public static final ObservationsCamera INSTANCE = new ObservationsCamera();

        /* JADX WARN: Illegal instructions before constructor call */
        private ObservationsCamera() {
            y4z y4zVar = y4z.ObservationsCamera;
            s5z s5zVar = s5z.e;
            super(y4zVar, CompletionTrigger.Viewed, 3);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ObservationsCamera);
        }

        public int hashCode() {
            return -684993025;
        }

        public String toString() {
            return "ObservationsCamera";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$RouteUpload;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class RouteUpload extends Tooltip {
        public static final RouteUpload INSTANCE = new RouteUpload();

        /* JADX WARN: Illegal instructions before constructor call */
        private RouteUpload() {
            y4z y4zVar = y4z.CustomRouteList;
            s5z s5zVar = s5z.e;
            super(y4zVar, CompletionTrigger.Viewed, 3);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RouteUpload);
        }

        public int hashCode() {
            return -1411831081;
        }

        public String toString() {
            return "RouteUpload";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TooltipSequence;", "", "tooltips", "", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "getTooltips", "()Ljava/util/List;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$NewUserSequence;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface TooltipSequence {
        List<Tooltip> getTooltips();
    }

    public /* synthetic */ Tooltip(y4z y4zVar, CompletionTrigger completionTrigger, int i) {
        this(null, null, y4zVar, (i & 8) != 0 ? new s5z(63) : s5z.f, completionTrigger);
    }

    public CompletionTrigger getCompletionTrigger() {
        return this.completionTrigger;
    }

    public String getDeeplinkKey() {
        return this.deeplinkKey;
    }

    public bge getFeature() {
        return this.feature;
    }

    public y4z getScreen() {
        return this.screen;
    }

    public s5z getVisibility() {
        return this.visibility;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Companion;", "", "<init>", "()V", "allTooltips", "", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<Tooltip> allTooltips() {
            List listI = tos.a.b(Tooltip.class).i();
            ArrayList arrayList = new ArrayList();
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                oz4.w(arrayList, ((ceh) it.next()).i());
            }
            ArrayList arrayListS0 = CollectionsKt.s0(listI, arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayListS0.iterator();
            while (it2.hasNext()) {
                Tooltip tooltip = (Tooltip) ((ceh) it2.next()).j();
                if (tooltip != null) {
                    arrayList2.add(tooltip);
                }
            }
            return CollectionsKt.B0(arrayList2, new Comparator() { // from class: com.alltrails.shared.tooltips.domain.Tooltip$Companion$allTooltips$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ed5.b(((Tooltip) t).getScreen(), ((Tooltip) t2).getScreen());
                }
            });
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u000eB\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\u0001\u000f¨\u0006\u0010"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Activity;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "Ls5z;", "visibility", "Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "completionTrigger", "<init>", "(Ls5z;Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;)V", "Ls5z;", "getVisibility", "()Ls5z;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "getCompletionTrigger", "()Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "ProfileMoved", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Activity$ProfileMoved;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class Activity extends Tooltip {
        private final CompletionTrigger completionTrigger;
        private final s5z visibility;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Activity$ProfileMoved;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Activity;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class ProfileMoved extends Activity {
            public static final ProfileMoved INSTANCE = new ProfileMoved();

            private ProfileMoved() {
                super(null, null, 3, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ProfileMoved);
            }

            public int hashCode() {
                return -1719408618;
            }

            public String toString() {
                return "ProfileMoved";
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Activity(s5z s5zVar, CompletionTrigger completionTrigger, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                s5z s5zVar2 = s5z.e;
                s5zVar = s5z.i;
            }
            this(s5zVar, (i & 2) != 0 ? CompletionTrigger.Dismissed : completionTrigger, null);
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public CompletionTrigger getCompletionTrigger() {
            return this.completionTrigger;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public s5z getVisibility() {
            return this.visibility;
        }

        public /* synthetic */ Activity(s5z s5zVar, CompletionTrigger completionTrigger, DefaultConstructorMarker defaultConstructorMarker) {
            this(s5zVar, completionTrigger);
        }

        private Activity(s5z s5zVar, CompletionTrigger completionTrigger) {
            super(y4z.Activity, completionTrigger, 11);
            this.visibility = s5zVar;
            this.completionTrigger = completionTrigger;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u000eB\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\u0001\u000f¨\u0006\u0010"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$ForYou;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "Ls5z;", "visibility", "Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "completionTrigger", "<init>", "(Ls5z;Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;)V", "Ls5z;", "getVisibility", "()Ls5z;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "getCompletionTrigger", "()Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "ProfileMoved", "Lcom/alltrails/shared/tooltips/domain/Tooltip$ForYou$ProfileMoved;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class ForYou extends Tooltip {
        private final CompletionTrigger completionTrigger;
        private final s5z visibility;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$ForYou$ProfileMoved;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$ForYou;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class ProfileMoved extends ForYou {
            public static final ProfileMoved INSTANCE = new ProfileMoved();

            private ProfileMoved() {
                super(null, null, 3, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ProfileMoved);
            }

            public int hashCode() {
                return 1807988527;
            }

            public String toString() {
                return "ProfileMoved";
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ForYou(s5z s5zVar, CompletionTrigger completionTrigger, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                s5z s5zVar2 = s5z.e;
                s5zVar = s5z.i;
            }
            this(s5zVar, (i & 2) != 0 ? CompletionTrigger.Dismissed : completionTrigger, null);
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public CompletionTrigger getCompletionTrigger() {
            return this.completionTrigger;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public s5z getVisibility() {
            return this.visibility;
        }

        public /* synthetic */ ForYou(s5z s5zVar, CompletionTrigger completionTrigger, DefaultConstructorMarker defaultConstructorMarker) {
            this(s5zVar, completionTrigger);
        }

        private ForYou(s5z s5zVar, CompletionTrigger completionTrigger) {
            super(y4z.ForYou, completionTrigger, 11);
            this.visibility = s5zVar;
            this.completionTrigger = completionTrigger;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u000eB\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\u0001\u000f¨\u0006\u0010"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Saved;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "Ls5z;", "visibility", "Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "completionTrigger", "<init>", "(Ls5z;Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;)V", "Ls5z;", "getVisibility", "()Ls5z;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "getCompletionTrigger", "()Lcom/alltrails/shared/tooltips/domain/Tooltip$CompletionTrigger;", "ProfileMoved", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Saved$ProfileMoved;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class Saved extends Tooltip {
        private final CompletionTrigger completionTrigger;
        private final s5z visibility;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Saved$ProfileMoved;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Saved;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class ProfileMoved extends Saved {
            public static final ProfileMoved INSTANCE = new ProfileMoved();

            private ProfileMoved() {
                super(null, null, 3, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ProfileMoved);
            }

            public int hashCode() {
                return 1685730532;
            }

            public String toString() {
                return "ProfileMoved";
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Saved(s5z s5zVar, CompletionTrigger completionTrigger, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                s5z s5zVar2 = s5z.e;
                s5zVar = s5z.i;
            }
            this(s5zVar, (i & 2) != 0 ? CompletionTrigger.Dismissed : completionTrigger, null);
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public CompletionTrigger getCompletionTrigger() {
            return this.completionTrigger;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public s5z getVisibility() {
            return this.visibility;
        }

        public /* synthetic */ Saved(s5z s5zVar, CompletionTrigger completionTrigger, DefaultConstructorMarker defaultConstructorMarker) {
            this(s5zVar, completionTrigger);
        }

        private Saved(s5z s5zVar, CompletionTrigger completionTrigger) {
            super(y4z.Saved, completionTrigger, 11);
            this.visibility = s5zVar;
            this.completionTrigger = completionTrigger;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0018\u0019\u001a\u001b\u001c\u001dB3\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0006\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "Lbge;", ggz.FEATURE, "", "deeplinkKey", "Ly4z;", "screen", "Ls5z;", "visibility", "<init>", "(Lbge;Ljava/lang/String;Ly4z;Ls5z;)V", "Lbge;", "getFeature", "()Lbge;", "Ljava/lang/String;", "getDeeplinkKey", "()Ljava/lang/String;", "Ly4z;", "getScreen", "()Ly4z;", "Ls5z;", "getVisibility", "()Ls5z;", "Fab", "HeatMap", "NewMapLayers", "LiveShare", "OutdoorLens", "TapPins", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$Fab;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$HeatMap;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$LiveShare;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$NewMapLayers;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$OutdoorLens;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$TapPins;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class Explore extends Tooltip {
        private final String deeplinkKey;
        private final bge feature;
        private final y4z screen;
        private final s5z visibility;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$Fab;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class Fab extends Explore {
            public static final Fab INSTANCE = new Fab();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private Fab() {
                super(null, "TooltipExploreFAB", null, s5z.e, 5, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Fab);
            }

            public int hashCode() {
                return -801862087;
            }

            public String toString() {
                return "Fab";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$HeatMap;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class HeatMap extends Explore {
            public static final HeatMap INSTANCE = new HeatMap();

            /* JADX WARN: Illegal instructions before constructor call */
            private HeatMap() {
                ree reeVar = ree.b;
                s5z s5zVar = s5z.e;
                super(reeVar, "TooltipExploreHeatMap", null, s5z.h, 4, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof HeatMap);
            }

            public int hashCode() {
                return -618105986;
            }

            public String toString() {
                return "HeatMap";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$LiveShare;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class LiveShare extends Explore {
            public static final LiveShare INSTANCE = new LiveShare();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private LiveShare() {
                super(null, null, null, s5z.f, 7, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof LiveShare);
            }

            public int hashCode() {
                return -518932475;
            }

            public String toString() {
                return "LiveShare";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$NewMapLayers;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class NewMapLayers extends Explore {
            public static final NewMapLayers INSTANCE = new NewMapLayers();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private NewMapLayers() {
                super(null, "TooltipExploreAdvancedMapLayers", null, s5z.e, 5, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NewMapLayers);
            }

            public int hashCode() {
                return -2022919924;
            }

            public String toString() {
                return "NewMapLayers";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$OutdoorLens;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class OutdoorLens extends Explore {
            public static final OutdoorLens INSTANCE = new OutdoorLens();

            /* JADX WARN: Illegal instructions before constructor call */
            private OutdoorLens() {
                ife ifeVar = ife.b;
                s5z s5zVar = s5z.e;
                super(ifeVar, null, null, s5z.h, 6, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OutdoorLens);
            }

            public int hashCode() {
                return 1530389580;
            }

            public String toString() {
                return "OutdoorLens";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore$TapPins;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Explore;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class TapPins extends Explore {
            public static final TapPins INSTANCE = new TapPins();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private TapPins() {
                super(null, null, null, s5z.j, 7, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TapPins);
            }

            public int hashCode() {
                return 1340294643;
            }

            public String toString() {
                return "TapPins";
            }
        }

        public /* synthetic */ Explore(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bgeVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? y4z.ExploreMap : y4zVar, s5zVar, null);
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public String getDeeplinkKey() {
            return this.deeplinkKey;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public bge getFeature() {
            return this.feature;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public y4z getScreen() {
            return this.screen;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public s5z getVisibility() {
            return this.visibility;
        }

        public /* synthetic */ Explore(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(bgeVar, str, y4zVar, s5zVar);
        }

        private Explore(bge bgeVar, String str, y4z y4zVar, s5z s5zVar) {
            super(bgeVar, str, y4zVar, s5zVar, CompletionTrigger.Viewed);
            this.feature = bgeVar;
            this.deeplinkKey = str;
            this.screen = y4zVar;
            this.visibility = s5zVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0018B5\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0001\u0019¨\u0006\u001a"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$ExploreList;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "Lbge;", ggz.FEATURE, "", "deeplinkKey", "Ly4z;", "screen", "Ls5z;", "visibility", "<init>", "(Lbge;Ljava/lang/String;Ly4z;Ls5z;)V", "Lbge;", "getFeature", "()Lbge;", "Ljava/lang/String;", "getDeeplinkKey", "()Ljava/lang/String;", "Ly4z;", "getScreen", "()Ly4z;", "Ls5z;", "getVisibility", "()Ls5z;", "MapCta", "Lcom/alltrails/shared/tooltips/domain/Tooltip$ExploreList$MapCta;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class ExploreList extends Tooltip {
        private final String deeplinkKey;
        private final bge feature;
        private final y4z screen;
        private final s5z visibility;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$ExploreList$MapCta;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$ExploreList;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class MapCta extends ExploreList {
            public static final MapCta INSTANCE = new MapCta();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private MapCta() {
                super(null, null, null, s5z.j, 7, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof MapCta);
            }

            public int hashCode() {
                return -216156124;
            }

            public String toString() {
                return "MapCta";
            }
        }

        public /* synthetic */ ExploreList(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bgeVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? y4z.ExploreList : y4zVar, s5zVar, null);
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public String getDeeplinkKey() {
            return this.deeplinkKey;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public bge getFeature() {
            return this.feature;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public y4z getScreen() {
            return this.screen;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public s5z getVisibility() {
            return this.visibility;
        }

        public /* synthetic */ ExploreList(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(bgeVar, str, y4zVar, s5zVar);
        }

        private ExploreList(bge bgeVar, String str, y4z y4zVar, s5z s5zVar) {
            super(bgeVar, str, y4zVar, s5zVar, CompletionTrigger.Viewed);
            this.feature = bgeVar;
            this.deeplinkKey = str;
            this.screen = y4zVar;
            this.visibility = s5zVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aB3\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0003\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "Lbge;", ggz.FEATURE, "", "deeplinkKey", "Ly4z;", "screen", "Ls5z;", "visibility", "<init>", "(Lbge;Ljava/lang/String;Ly4z;Ls5z;)V", "Lbge;", "getFeature", "()Lbge;", "Ljava/lang/String;", "getDeeplinkKey", "()Ljava/lang/String;", "Ly4z;", "getScreen", "()Ly4z;", "Ls5z;", "getVisibility", "()Ls5z;", "TrailConditions", "KeepScreenOn", "TakeMeThere", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator$KeepScreenOn;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator$TakeMeThere;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator$TrailConditions;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class Navigator extends Tooltip {
        private final String deeplinkKey;
        private final bge feature;
        private final y4z screen;
        private final s5z visibility;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator$KeepScreenOn;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class KeepScreenOn extends Navigator {
            public static final KeepScreenOn INSTANCE = new KeepScreenOn();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private KeepScreenOn() {
                super(null, "TooltipNavigatorKeepScreenOn", null, s5z.f, 5, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof KeepScreenOn);
            }

            public int hashCode() {
                return -1287254758;
            }

            public String toString() {
                return "KeepScreenOn";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator$TakeMeThere;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class TakeMeThere extends Navigator {
            public static final TakeMeThere INSTANCE = new TakeMeThere();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private TakeMeThere() {
                super(null, "TooltipNavigatorTakeMeThere", null, s5z.f, 5, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TakeMeThere);
            }

            public int hashCode() {
                return -723466021;
            }

            public String toString() {
                return "TakeMeThere";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator$TrailConditions;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$Navigator;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class TrailConditions extends Navigator {
            public static final TrailConditions INSTANCE = new TrailConditions();

            /* JADX WARN: Illegal instructions before constructor call */
            private TrailConditions() {
                mee meeVar = mee.b;
                s5z s5zVar = s5z.e;
                super(meeVar, "TooltipNavigatorTrailConditions", null, s5z.e, 4, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TrailConditions);
            }

            public int hashCode() {
                return -1512051180;
            }

            public String toString() {
                return "TrailConditions";
            }
        }

        public /* synthetic */ Navigator(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bgeVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? y4z.Navigator : y4zVar, s5zVar, null);
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public String getDeeplinkKey() {
            return this.deeplinkKey;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public bge getFeature() {
            return this.feature;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public y4z getScreen() {
            return this.screen;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public s5z getVisibility() {
            return this.visibility;
        }

        public /* synthetic */ Navigator(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(bgeVar, str, y4zVar, s5zVar);
        }

        private Navigator(bge bgeVar, String str, y4z y4zVar, s5z s5zVar) {
            super(bgeVar, str, y4zVar, s5zVar, CompletionTrigger.Viewed);
            this.feature = bgeVar;
            this.deeplinkKey = str;
            this.screen = y4zVar;
            this.visibility = s5zVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0018B3\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0001\u0019¨\u0006\u001a"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$RecordingDetail;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "Lbge;", ggz.FEATURE, "", "deeplinkKey", "Ly4z;", "screen", "Ls5z;", "visibility", "<init>", "(Lbge;Ljava/lang/String;Ly4z;Ls5z;)V", "Lbge;", "getFeature", "()Lbge;", "Ljava/lang/String;", "getDeeplinkKey", "()Ljava/lang/String;", "Ly4z;", "getScreen", "()Ly4z;", "Ls5z;", "getVisibility", "()Ls5z;", "CropRecording", "Lcom/alltrails/shared/tooltips/domain/Tooltip$RecordingDetail$CropRecording;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class RecordingDetail extends Tooltip {
        private final String deeplinkKey;
        private final bge feature;
        private final y4z screen;
        private final s5z visibility;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$RecordingDetail$CropRecording;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$RecordingDetail;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class CropRecording extends RecordingDetail {
            public static final CropRecording INSTANCE = new CropRecording();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private CropRecording() {
                super(null, null, null, s5z.f, 7, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof CropRecording);
            }

            public int hashCode() {
                return 1232747970;
            }

            public String toString() {
                return "CropRecording";
            }
        }

        public /* synthetic */ RecordingDetail(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bgeVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? y4z.RecordingDetail : y4zVar, s5zVar, null);
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public String getDeeplinkKey() {
            return this.deeplinkKey;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public bge getFeature() {
            return this.feature;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public y4z getScreen() {
            return this.screen;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public s5z getVisibility() {
            return this.visibility;
        }

        public /* synthetic */ RecordingDetail(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(bgeVar, str, y4zVar, s5zVar);
        }

        private RecordingDetail(bge bgeVar, String str, y4z y4zVar, s5z s5zVar) {
            super(bgeVar, str, y4zVar, s5zVar, CompletionTrigger.Viewed);
            this.feature = bgeVar;
            this.deeplinkKey = str;
            this.screen = y4zVar;
            this.visibility = s5zVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0018\u0019\u001a\u001b\u001c\u001d\u001eB3\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0007\u001f !\"#$%¨\u0006&"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "Lbge;", ggz.FEATURE, "", "deeplinkKey", "Ly4z;", "screen", "Ls5z;", "visibility", "<init>", "(Lbge;Ljava/lang/String;Ly4z;Ls5z;)V", "Lbge;", "getFeature", "()Lbge;", "Ljava/lang/String;", "getDeeplinkKey", "()Ljava/lang/String;", "Ly4z;", "getScreen", "()Ly4z;", "Ls5z;", "getVisibility", "()Ls5z;", "CustomRouteEditor", "SendToGarmin", "SendToCoros", "HikeTogetherGtm", "MapCta", "Save", "NewUserSequence", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$CustomRouteEditor;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$HikeTogetherGtm;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$MapCta;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$NewUserSequence;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$Save;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$SendToCoros;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$SendToGarmin;", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static abstract class TrailDetail extends Tooltip {
        private final String deeplinkKey;
        private final bge feature;
        private final y4z screen;
        private final s5z visibility;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$CustomRouteEditor;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class CustomRouteEditor extends TrailDetail {
            public static final CustomRouteEditor INSTANCE = new CustomRouteEditor();

            /* JADX WARN: Illegal instructions before constructor call */
            private CustomRouteEditor() {
                tee teeVar = tee.b;
                s5z s5zVar = s5z.e;
                super(teeVar, "TooltipTrailDetailCustomRoute", null, s5z.g, 4, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof CustomRouteEditor);
            }

            public int hashCode() {
                return -1510853509;
            }

            public String toString() {
                return "CustomRouteEditor";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$HikeTogetherGtm;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class HikeTogetherGtm extends TrailDetail {
            public static final HikeTogetherGtm INSTANCE = new HikeTogetherGtm();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private HikeTogetherGtm() {
                super(null, "hike-together", null, s5z.e, 5, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof HikeTogetherGtm);
            }

            public int hashCode() {
                return 1112977537;
            }

            public String toString() {
                return "HikeTogetherGtm";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$MapCta;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class MapCta extends TrailDetail {
            public static final MapCta INSTANCE = new MapCta();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private MapCta() {
                super(null, null, null, s5z.j, 7, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof MapCta);
            }

            public int hashCode() {
                return 1697031486;
            }

            public String toString() {
                return "MapCta";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$NewUserSequence;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TooltipSequence;", "<init>", "()V", "tooltips", "", "Lcom/alltrails/shared/tooltips/domain/Tooltip;", "getTooltips", "()Ljava/util/List;", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class NewUserSequence extends TrailDetail implements TooltipSequence {
            public static final NewUserSequence INSTANCE = new NewUserSequence();
            private static final List<Tooltip> tooltips = iz4.j(MapCta.INSTANCE, Save.INSTANCE);

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private NewUserSequence() {
                super(null, null, null, s5z.j, 7, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NewUserSequence);
            }

            @Override // com.alltrails.shared.tooltips.domain.Tooltip.TooltipSequence
            public List<Tooltip> getTooltips() {
                return tooltips;
            }

            public int hashCode() {
                return 230103938;
            }

            public String toString() {
                return "NewUserSequence";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$Save;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class Save extends TrailDetail {
            public static final Save INSTANCE = new Save();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private Save() {
                super(null, null, null, s5z.j, 7, null);
                s5z s5zVar = s5z.e;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Save);
            }

            public int hashCode() {
                return 1490211367;
            }

            public String toString() {
                return "Save";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$SendToCoros;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class SendToCoros extends TrailDetail {
            public static final SendToCoros INSTANCE = new SendToCoros();

            /* JADX WARN: Illegal instructions before constructor call */
            private SendToCoros() {
                nfe nfeVar = nfe.b;
                s5z s5zVar = s5z.e;
                super(nfeVar, null, null, s5z.i, 6, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SendToCoros);
            }

            public int hashCode() {
                return -452618339;
            }

            public String toString() {
                return "SendToCoros";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail$SendToGarmin;", "Lcom/alltrails/shared/tooltips/domain/Tooltip$TrailDetail;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AllTrails.shared:shared-tooltips-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class SendToGarmin extends TrailDetail {
            public static final SendToGarmin INSTANCE = new SendToGarmin();

            /* JADX WARN: Illegal instructions before constructor call */
            private SendToGarmin() {
                ofe ofeVar = ofe.b;
                s5z s5zVar = s5z.e;
                super(ofeVar, null, null, s5z.i, 6, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SendToGarmin);
            }

            public int hashCode() {
                return -1044681433;
            }

            public String toString() {
                return "SendToGarmin";
            }
        }

        public /* synthetic */ TrailDetail(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bgeVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? y4z.TrailDetail : y4zVar, s5zVar, null);
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public String getDeeplinkKey() {
            return this.deeplinkKey;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public bge getFeature() {
            return this.feature;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public y4z getScreen() {
            return this.screen;
        }

        @Override // com.alltrails.shared.tooltips.domain.Tooltip
        public s5z getVisibility() {
            return this.visibility;
        }

        public /* synthetic */ TrailDetail(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(bgeVar, str, y4zVar, s5zVar);
        }

        private TrailDetail(bge bgeVar, String str, y4z y4zVar, s5z s5zVar) {
            super(bgeVar, str, y4zVar, s5zVar, CompletionTrigger.Viewed);
            this.feature = bgeVar;
            this.deeplinkKey = str;
            this.screen = y4zVar;
            this.visibility = s5zVar;
        }
    }

    public Tooltip(bge bgeVar, String str, y4z y4zVar, s5z s5zVar, CompletionTrigger completionTrigger) {
        this.feature = bgeVar;
        this.deeplinkKey = str;
        this.screen = y4zVar;
        this.visibility = s5zVar;
        this.completionTrigger = completionTrigger;
    }
}
