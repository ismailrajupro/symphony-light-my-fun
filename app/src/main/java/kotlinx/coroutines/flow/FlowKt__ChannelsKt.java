package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.ValueOrClosed;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007\u001a0\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\nH\u0007\u001a/\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a&\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"asFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "Lkotlinx/coroutines/channels/BroadcastChannel;", "broadcastIn", "scope", "Lkotlinx/coroutines/CoroutineScope;", "start", "Lkotlinx/coroutines/CoroutineStart;", "consumeAsFlow", "Lkotlinx/coroutines/channels/ReceiveChannel;", "emitAll", "", "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produceIn", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 15}, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__ChannelsKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: Channels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0087@"}, d2 = {"emitAll", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "Lkotlinx/coroutines/channels/ReceiveChannel;", "continuation", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {45, 56}, m = "emitAll", n = {"$this$emitAll", "channel", "cause", "$this$run", "$this$emitAll", "channel", "cause", "result"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt.emitAll((FlowCollector) null, (ReceiveChannel) null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:13:0x0037, B:23:0x0061, B:27:0x0076, B:29:0x0082, B:33:0x008e, B:34:0x008f, B:18:0x0055), top: B:44:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:13:0x0037, B:23:0x0061, B:27:0x0076, B:29:0x0082, B:33:0x008e, B:34:0x008f, B:18:0x0055), top: B:44:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00a1 -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object emitAll(FlowCollector<? super T> flowCollector, ReceiveChannel<? extends T> receiveChannel, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        Throwable th2;
        FlowCollector<? super T> flowCollector2;
        Object holder;
        Object objReceiveOrClosed;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                th = (Throwable) null;
                anonymousClass1.L$0 = flowCollector;
                anonymousClass1.L$1 = receiveChannel;
                anonymousClass1.L$2 = th;
                anonymousClass1.L$3 = flowCollector;
                anonymousClass1.label = 1;
                objReceiveOrClosed = receiveChannel.receiveOrClosed(anonymousClass1);
                if (objReceiveOrClosed == coroutine_suspended) {
                }
            } else if (i == 1) {
                th2 = (Throwable) anonymousClass1.L$2;
                receiveChannel = (ReceiveChannel) anonymousClass1.L$1;
                flowCollector2 = (FlowCollector) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                holder = ((ValueOrClosed) obj).getHolder();
                if (!ValueOrClosed.m997isClosedimpl(holder)) {
                }
            } else if (i == 2) {
                Object obj2 = anonymousClass1.L$3;
                th2 = (Throwable) anonymousClass1.L$2;
                receiveChannel = (ReceiveChannel) anonymousClass1.L$1;
                flowCollector2 = (FlowCollector) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                th = th2;
                flowCollector = flowCollector2;
                anonymousClass1.L$0 = flowCollector;
                anonymousClass1.L$1 = receiveChannel;
                anonymousClass1.L$2 = th;
                anonymousClass1.L$3 = flowCollector;
                anonymousClass1.label = 1;
                objReceiveOrClosed = receiveChannel.receiveOrClosed(anonymousClass1);
                if (objReceiveOrClosed == coroutine_suspended) {
                    return coroutine_suspended;
                }
                flowCollector2 = flowCollector;
                th2 = th;
                obj = objReceiveOrClosed;
                holder = ((ValueOrClosed) obj).getHolder();
                if (!ValueOrClosed.m997isClosedimpl(holder)) {
                    Throwable thM993getCloseCauseimpl = ValueOrClosed.m993getCloseCauseimpl(holder);
                    if (thM993getCloseCauseimpl != null) {
                        throw thM993getCloseCauseimpl;
                    }
                    ChannelsKt.cancelConsumed(receiveChannel, th2);
                    return Unit.INSTANCE;
                }
                Object objM994getValueimpl = ValueOrClosed.m994getValueimpl(holder);
                anonymousClass1.L$0 = flowCollector2;
                anonymousClass1.L$1 = receiveChannel;
                anonymousClass1.L$2 = th2;
                anonymousClass1.L$3 = holder;
                anonymousClass1.label = 2;
                if (flowCollector2.emit(objM994getValueimpl, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th = th2;
                flowCollector = flowCollector2;
                anonymousClass1.L$0 = flowCollector;
                anonymousClass1.L$1 = receiveChannel;
                anonymousClass1.L$2 = th;
                anonymousClass1.L$3 = flowCollector;
                anonymousClass1.label = 1;
                objReceiveOrClosed = receiveChannel.receiveOrClosed(anonymousClass1);
                if (objReceiveOrClosed == coroutine_suspended) {
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } finally {
        }
    }

    public static final <T> Flow<T> consumeAsFlow(ReceiveChannel<? extends T> consumeAsFlow) {
        Intrinsics.checkParameterIsNotNull(consumeAsFlow, "$this$consumeAsFlow");
        return new ConsumeAsFlow(consumeAsFlow, null, 0, 6, null);
    }

    public static /* synthetic */ BroadcastChannel broadcastIn$default(Flow flow, CoroutineScope coroutineScope, CoroutineStart coroutineStart, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.LAZY;
        }
        return FlowKt.broadcastIn(flow, coroutineScope, coroutineStart);
    }

    public static final <T> BroadcastChannel<T> broadcastIn(Flow<? extends T> broadcastIn, CoroutineScope scope, CoroutineStart start) {
        Intrinsics.checkParameterIsNotNull(broadcastIn, "$this$broadcastIn");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(start, "start");
        return ChannelFlowKt.asChannelFlow(broadcastIn).broadcastImpl(scope, start);
    }

    public static final <T> ReceiveChannel<T> produceIn(Flow<? extends T> produceIn, CoroutineScope scope) {
        Intrinsics.checkParameterIsNotNull(produceIn, "$this$produceIn");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return ChannelFlowKt.asChannelFlow(produceIn).produceImpl(scope);
    }

    public static final <T> Flow<T> asFlow(final BroadcastChannel<T> asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new Flow<T>() { // from class: kotlinx.coroutines.flow.FlowKt__ChannelsKt$asFlow$$inlined$unsafeFlow$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                return FlowKt.emitAll(flowCollector, asFlow.openSubscription(), (Continuation<? super Unit>) continuation);
            }
        };
    }
}
