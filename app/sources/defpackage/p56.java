package defpackage;

import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u0007J\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0007J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u001a2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001e\u0010\u0007J\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010\u0007J\u001a\u0010!\u001a\u00020\u001f2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b!\u0010\u000bJ#\u0010$\u001a\u00020\u001a2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010#\u001a\u00020\"H'¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b&\u0010\u0007J\u001f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\b\b\u0001\u0010(\u001a\u00020'H'¢\u0006\u0004\b)\u0010*J5\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010+\u001a\u0004\u0018\u00010'2\b\b\u0003\u0010-\u001a\u00020,H'¢\u0006\u0004\b.\u0010/J4\u00102\u001a\u00020\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u000e\b\u0001\u00101\u001a\b\u0012\u0004\u0012\u00020\u0002002\b\b\u0003\u0010-\u001a\u00020,H§@¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010(\u001a\u00020'H'¢\u0006\u0004\b4\u0010*J\u001f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010(\u001a\u00020'H'¢\u0006\u0004\b5\u0010*J \u00106\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\b\b\u0001\u0010(\u001a\u00020'H§@¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H'¢\u0006\u0004\b8\u00109J\"\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\n\b\u0003\u0010:\u001a\u0004\u0018\u00010,H§@¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b=\u0010\u0007J\u001f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010(\u001a\u00020'H'¢\u0006\u0004\b>\u0010*J\u001a\u0010?\u001a\u00020\u001d2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b?\u0010\u000bJ\u001a\u0010@\u001a\u00020\u001d2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b@\u0010\u000bJ \u0010D\u001a\b\u0012\u0004\u0012\u00020C0\b2\b\b\u0001\u0010B\u001a\u00020AH§@¢\u0006\u0004\bD\u0010E¨\u0006FÀ\u0006\u0003"}, d2 = {"Lp56;", "", "", "userId", "Lddw;", "Lrv5;", "getConnectionSuggestions", "(J)Lddw;", "Llbt;", "Lm06;", "getConnectionContactSuggestions", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp06;", "getConnectionCounts", "Le56;", "getConnectionContactSuggestionsManualPath", "getConnectionRequests", "currentUserId", "otherUserId", "Luz5;", "executeGetConnectionToOtherUser", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConnectionToOtherUser", "(JJ)Lddw;", "Lu96;", "contactBookUploadForm", "Lxd5;", "putContactBook", "(JLu96;)Lxd5;", "Ll36;", "getContactBookStatus", "Ly36;", "getConnectionIntegrations", "getConnectionIntegrationsResultAsSuspend", "Lb9c;", "facebookTokenUploadForm", "putFacebookToken", "(JLb9c;)Lxd5;", "getFacebookTokenStatus", "", RtspHeaders.Values.URL, "patchConnectionUpdate", "(Ljava/lang/String;)Lddw;", "status", "", "itemCount", "getConnectionStatusesForUser", "(JLjava/lang/String;I)Lddw;", "", "userIds", "getConnectionStatusesForUserByIds", "(JLjava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNewFollowers", "getConnectionByCursor", "executeGetConnectionsByCursor", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBlockedConnections", "()Lddw;", MapboxMap.QFE_LIMIT, "executeGetBlockedConnections", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMutualConnections", "getMutualConnectionsByCursor", "deleteFacebookFriendsSync", "removeSyncedContacts", "Lr56;", "userSearchRequest", "Ls56;", "getUserSearchResult", "(Lr56;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface p56 {
    static /* synthetic */ Object executeGetBlockedConnections$default(p56 p56Var, Integer num, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: executeGetBlockedConnections");
            return null;
        }
        if ((i & 1) != 0) {
            num = null;
        }
        return p56Var.executeGetBlockedConnections(num, continuation);
    }

    static /* synthetic */ ddw getConnectionStatusesForUser$default(p56 p56Var, long j, String str, int i, int i2, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getConnectionStatusesForUser");
            return null;
        }
        if ((i2 & 4) != 0) {
            i = 20;
        }
        return p56Var.getConnectionStatusesForUser(j, str, i);
    }

    static /* synthetic */ Object getConnectionStatusesForUserByIds$default(p56 p56Var, long j, List list, int i, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getConnectionStatusesForUserByIds");
            return null;
        }
        if ((i2 & 4) != 0) {
            i = 20;
        }
        return p56Var.getConnectionStatusesForUserByIds(j, list, i, continuation);
    }

    @cx7("connect/users/{userId}/identities/facebook")
    Object deleteFacebookFriendsSync(@pqp("userId") long j, Continuation<? super l36> continuation);

    @c6e("connect/v0/my/blocks")
    Object executeGetBlockedConnections(@itr(MapboxMap.QFE_LIMIT) Integer num, Continuation<? super lbt<e56>> continuation);

    @c6e("connect/users/{userId}/connections/{otherUserId}")
    Object executeGetConnectionToOtherUser(@pqp("userId") long j, @pqp("otherUserId") long j2, Continuation<? super lbt<uz5>> continuation);

    @c6e
    Object executeGetConnectionsByCursor(@zp10 String str, Continuation<? super lbt<e56>> continuation);

    @c6e("connect/v0/my/blocks")
    ddw<e56> getBlockedConnections();

    @c6e
    ddw<e56> getConnectionByCursor(@zp10 String url);

    @c6e("connect/users/{userId}?include=contacts")
    Object getConnectionContactSuggestions(@pqp("userId") long j, Continuation<? super lbt<m06>> continuation);

    @c6e("connect/users/{userId}/connections?limit=22&filter%5Bstatuses%5D=contact-of")
    ddw<e56> getConnectionContactSuggestionsManualPath(@pqp("userId") long userId);

    @c6e("connect/users/{userId}?include=counts")
    Object getConnectionCounts(@pqp("userId") long j, Continuation<? super lbt<p06>> continuation);

    @c6e("connect/users/{userId}/contact-uploads")
    ddw<y36> getConnectionIntegrations(@pqp("userId") long userId);

    @c6e("connect/users/{userId}/contact-uploads")
    Object getConnectionIntegrationsResultAsSuspend(@pqp("userId") long j, Continuation<? super y36> continuation);

    @c6e("connect/users/{userId}?include=follow-requests.received")
    ddw<rv5> getConnectionRequests(@pqp("userId") long userId);

    @c6e("connect/users/{userId}/connections")
    ddw<e56> getConnectionStatusesForUser(@pqp("userId") long userId, @itr("filter[statuses]") String status, @itr(MapboxMap.QFE_LIMIT) int itemCount);

    @c6e("connect/users/{userId}/connections")
    Object getConnectionStatusesForUserByIds(@pqp("userId") long j, @itr("filter[userIds]") List<Long> list, @itr(MapboxMap.QFE_LIMIT) int i, Continuation<? super e56> continuation);

    @c6e("connect/users/{userId}?include=suggestions")
    ddw<rv5> getConnectionSuggestions(@pqp("userId") long userId);

    @c6e("connect/users/{userId}/connections/{otherUserId}")
    ddw<uz5> getConnectionToOtherUser(@pqp("userId") long currentUserId, @pqp("otherUserId") long otherUserId);

    @c6e("connect/users/{userId}/contact-uploads/contact-book")
    ddw<l36> getContactBookStatus(@pqp("userId") long userId);

    @c6e("connect/users/{userId}/contact-uploads/facebook")
    ddw<l36> getFacebookTokenStatus(@pqp("userId") long userId);

    @c6e("connect/v0/my/mutuals/{userId}")
    ddw<e56> getMutualConnections(@pqp("userId") long userId);

    @c6e
    ddw<e56> getMutualConnectionsByCursor(@zp10 String url);

    @c6e
    ddw<e56> getNewFollowers(@zp10 String url);

    @lro("connect/v0/users/search")
    Object getUserSearchResult(@sf3 r56 r56Var, Continuation<? super lbt<s56>> continuation);

    @ero
    ddw<uz5> patchConnectionUpdate(@zp10 String url);

    @mro("connect/users/{userId}/contact-uploads/contact-book")
    xd5 putContactBook(@pqp("userId") long userId, @sf3 u96 contactBookUploadForm);

    @mro("connect/users/{userId}/contact-uploads/facebook")
    xd5 putFacebookToken(@pqp("userId") long userId, @sf3 b9c facebookTokenUploadForm);

    @cx7("connect/users/{userId}/contact-uploads/contact-book")
    Object removeSyncedContacts(@pqp("userId") long j, Continuation<? super l36> continuation);
}
