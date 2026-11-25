package defpackage;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mlc {
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a extends mlc {
        public static final int $stable = 8;
        private final olc feedItemReactionsSummary;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(olc olcVar) {
            super(null);
            olcVar.getClass();
            this.feedItemReactionsSummary = olcVar;
        }

        public static /* synthetic */ a copy$default(a aVar, olc olcVar, int i, Object obj) {
            if ((i & 1) != 0) {
                olcVar = aVar.feedItemReactionsSummary;
            }
            return aVar.copy(olcVar);
        }

        public final olc component1() {
            return this.feedItemReactionsSummary;
        }

        public final a copy(olc olcVar) {
            olcVar.getClass();
            return new a(olcVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.f(this.feedItemReactionsSummary, ((a) obj).feedItemReactionsSummary);
        }

        public final olc getFeedItemReactionsSummary() {
            return this.feedItemReactionsSummary;
        }

        public int hashCode() {
            return this.feedItemReactionsSummary.hashCode();
        }

        public String toString() {
            return "Loaded(feedItemReactionsSummary=" + this.feedItemReactionsSummary + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class b extends mlc {
        public static final int $stable = 8;
        private final lpc feedItemReactionsSummary;
        private final Map<jlc, Boolean> optimisticFeedStatusOverrides;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Map<jlc, Boolean> map, lpc lpcVar) {
            super(null);
            map.getClass();
            lpcVar.getClass();
            this.optimisticFeedStatusOverrides = map;
            this.feedItemReactionsSummary = lpcVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b copy$default(b bVar, Map map, lpc lpcVar, int i, Object obj) {
            if ((i & 1) != 0) {
                map = bVar.optimisticFeedStatusOverrides;
            }
            if ((i & 2) != 0) {
                lpcVar = bVar.feedItemReactionsSummary;
            }
            return bVar.copy(map, lpcVar);
        }

        public final Map<jlc, Boolean> component1() {
            return this.optimisticFeedStatusOverrides;
        }

        public final lpc component2() {
            return this.feedItemReactionsSummary;
        }

        public final b copy(Map<jlc, Boolean> map, lpc lpcVar) {
            map.getClass();
            lpcVar.getClass();
            return new b(map, lpcVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.optimisticFeedStatusOverrides, bVar.optimisticFeedStatusOverrides) && Intrinsics.f(this.feedItemReactionsSummary, bVar.feedItemReactionsSummary);
        }

        public final lpc getFeedItemReactionsSummary() {
            return this.feedItemReactionsSummary;
        }

        public final Map<jlc, Boolean> getOptimisticFeedStatusOverrides() {
            return this.optimisticFeedStatusOverrides;
        }

        public int hashCode() {
            return this.feedItemReactionsSummary.hashCode() + (this.optimisticFeedStatusOverrides.hashCode() * 31);
        }

        public String toString() {
            return "Loading(optimisticFeedStatusOverrides=" + this.optimisticFeedStatusOverrides + ", feedItemReactionsSummary=" + this.feedItemReactionsSummary + ")";
        }
    }

    public /* synthetic */ mlc(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private mlc() {
    }
}
