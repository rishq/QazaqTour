package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JK\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH'¢\u0006\u0004\b\f\u0010\rJB\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\u000f\u0010\u0010JK\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00042\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH'¢\u0006\u0004\b\u0012\u0010\u0013J{\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0018H'¢\u0006\u0004\b\f\u0010\u001aJ\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H'¢\u0006\u0004\b\u001c\u0010\u001dJ8\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\b\b\u0001\u0010\u001b\u001a\u00020\u00042\u0016\b\u0001\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\u001e\u0010\u001fJD\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\b\b\u0001\u0010 \u001a\u00020\u00042\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u00042\u0016\b\u0001\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\"\u0010#J*\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u000e2\b\b\u0001\u0010\u001b\u001a\u00020\u00042\b\b\u0001\u0010%\u001a\u00020$H§@¢\u0006\u0004\b'\u0010(J \u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H§@¢\u0006\u0004\b*\u0010+J*\u0010-\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\b\b\u0001\u0010 \u001a\u00020\u00042\b\b\u0001\u0010,\u001a\u00020\u0004H§@¢\u0006\u0004\b-\u0010.J \u00100\u001a\b\u0012\u0004\u0012\u00020/0\u000e2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H§@¢\u0006\u0004\b0\u0010+¨\u00061À\u0006\u0003"}, d2 = {"Lcoc;", "", "", "userId", "", "feedId", "", "itemCount", "", "feedItemVersions", "Lqgn;", "Ldmc;", "getFeed", "(JLjava/lang/String;ILjava/util/Map;)Lqgn;", "Llbt;", "getProfileFeed", "(JILjava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location", "getLocalFeed", "(JILjava/lang/String;Ljava/util/Map;)Lqgn;", "", "latitude", "longitude", "locationId", "", "nearby", "(JLjava/lang/String;ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)Lqgn;", RtspHeaders.Values.URL, "getFeedByCursor", "(Ljava/lang/String;)Lqgn;", "getSinglePostByUrl", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postId", "commentId", "getSinglePostById", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzd3;", "comment", "Lqd3;", "submitNewCommentByUrl", "(Ljava/lang/String;Lzd3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lud3;", "getCommentsPageByUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commentPage", "getCommentsPageByPostId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lae3;", "deleteCommentByUrl", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface coc {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ qgn getFeed$default(coc cocVar, long j, String str, int i, Double d, Double d2, String str2, Map map, Boolean bool, int i2, Object obj) {
        if (obj == null) {
            return cocVar.getFeed(j, str, (i2 & 4) != 0 ? 10 : i, (i2 & 8) != 0 ? null : d, (i2 & 16) != 0 ? null : d2, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : map, (i2 & 128) != 0 ? null : bool);
        }
        k530.o("Super calls with default arguments not supported in this target, function: getFeed");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ qgn getLocalFeed$default(coc cocVar, long j, int i, String str, Map map, int i2, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getLocalFeed");
            return null;
        }
        if ((i2 & 2) != 0) {
            i = 10;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            map = null;
        }
        return cocVar.getLocalFeed(j, i3, str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getProfileFeed$default(coc cocVar, long j, int i, Map map, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getProfileFeed");
            return null;
        }
        if ((i2 & 2) != 0) {
            i = 10;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            map = null;
        }
        return cocVar.getProfileFeed(j, i3, map, continuation);
    }

    @cx7
    Object deleteCommentByUrl(@zp10 String str, Continuation<? super lbt<ae3>> continuation);

    @c6e("community/blazes/v0/posts/{postId}/comments")
    Object getCommentsPageByPostId(@pqp("postId") String str, @itr("commentPage") String str2, Continuation<? super lbt<ud3>> continuation);

    @c6e
    Object getCommentsPageByUrl(@zp10 String str, Continuation<? super lbt<ud3>> continuation);

    @c6e("community/blazes/v0/users/{userId}/feeds/{feedId}")
    qgn<dmc> getFeed(@pqp("userId") long userId, @pqp("feedId") String feedId, @itr("itemCount") int itemCount, @itr("lat") Double latitude, @itr("lng") Double longitude, @itr("location") String locationId, @ltr Map<String, String> feedItemVersions, @itr("nearby") Boolean nearby);

    @c6e("community/blazes/v0/users/{userId}/feeds/{feedId}")
    qgn<dmc> getFeed(@pqp("userId") long userId, @pqp("feedId") String feedId, @itr("itemCount") int itemCount, @ltr Map<String, String> feedItemVersions);

    @c6e
    qgn<dmc> getFeedByCursor(@zp10 String url);

    @c6e("community/blazes/v0/users/{userId}/feeds/local")
    qgn<dmc> getLocalFeed(@pqp("userId") long userId, @itr("itemCount") int itemCount, @itr("location") String location, @ltr Map<String, String> feedItemVersions);

    @c6e("community/blazes/v0/users/{userId}/profile-feed")
    Object getProfileFeed(@pqp("userId") long j, @itr("itemCount") int i, @ltr Map<String, String> map, Continuation<? super lbt<dmc>> continuation);

    @c6e("/api/alltrails/community/blazes/v0/posts/{postId}")
    Object getSinglePostById(@pqp("postId") String str, @itr("commentId") String str2, @ltr Map<String, String> map, Continuation<? super lbt<dmc>> continuation);

    @c6e
    Object getSinglePostByUrl(@zp10 String str, @ltr Map<String, String> map, Continuation<? super lbt<dmc>> continuation);

    @lro
    Object submitNewCommentByUrl(@zp10 String str, @sf3 zd3 zd3Var, Continuation<? super lbt<qd3>> continuation);

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ qgn getFeed$default(coc cocVar, long j, String str, int i, Map map, int i2, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getFeed");
            return null;
        }
        if ((i2 & 4) != 0) {
            i = 10;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            map = null;
        }
        return cocVar.getFeed(j, str, i3, map);
    }
}
