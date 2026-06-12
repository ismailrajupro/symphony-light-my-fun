package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.EventLoop_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.TimeSource;
import kotlinx.coroutines.TimeSourceKt;

/* JADX INFO: compiled from: TickerChannels.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a/\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"fixedDelayTicker", "", "delayMillis", "", "initialDelayMillis", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "(JJLkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fixedPeriodTicker", "ticker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "context", "Lkotlin/coroutines/CoroutineContext;", "mode", "Lkotlinx/coroutines/channels/TickerMode;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 15})
public final class TickerChannelsKt {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TickerMode.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[TickerMode.FIXED_PERIOD.ordinal()] = 1;
            iArr[TickerMode.FIXED_DELAY.ordinal()] = 2;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1, reason: invalid class name */
    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0082@"}, d2 = {"fixedDelayTicker", "", "delayMillis", "", "initialDelayMillis", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "", "continuation", "Lkotlin/coroutines/Continuation;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {106, 108, 109}, m = "fixedDelayTicker", n = {"delayMillis", "initialDelayMillis", "channel", "delayMillis", "initialDelayMillis", "channel", "delayMillis", "initialDelayMillis", "channel"}, s = {"J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.fixedDelayTicker(0L, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0082@"}, d2 = {"fixedPeriodTicker", "", "delayMillis", "", "initialDelayMillis", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "", "continuation", "Lkotlin/coroutines/Continuation;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {84, 88, 94, 96}, m = "fixedPeriodTicker", n = {"delayMillis", "initialDelayMillis", "channel", "deadline", "delayMillis", "initialDelayMillis", "channel", "deadline", "delayNs", "delayMillis", "initialDelayMillis", "channel", "deadline", "delayNs", "now", "nextDelay", "adjustedDelay", "delayMillis", "initialDelayMillis", "channel", "deadline", "delayNs", "now", "nextDelay"}, s = {"J$0", "J$1", "L$0", "J$2", "J$0", "J$1", "L$0", "J$2", "J$3", "J$0", "J$1", "L$0", "J$2", "J$3", "J$4", "J$5", "J$6", "J$0", "J$1", "L$0", "J$2", "J$3", "J$4", "J$5"})
    static final class C01421 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        long J$4;
        long J$5;
        long J$6;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01421(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.fixedPeriodTicker(0L, 0L, null, this);
        }
    }

    public static /* synthetic */ ReceiveChannel ticker$default(long j, long j2, CoroutineContext coroutineContext, TickerMode tickerMode, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        if ((i & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 8) != 0) {
            tickerMode = TickerMode.FIXED_PERIOD;
        }
        return ticker(j, j2, coroutineContext, tickerMode);
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$ticker$3, reason: invalid class name */
    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", f = "TickerChannels.kt", i = {0, 1}, l = {72, 73}, m = "invokeSuspend", n = {"$this$produce", "$this$produce"}, s = {"L$0", "L$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMillis;
        final /* synthetic */ long $initialDelayMillis;
        final /* synthetic */ TickerMode $mode;
        Object L$0;
        int label;
        private ProducerScope p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(TickerMode tickerMode, long j, long j2, Continuation continuation) {
            super(2, continuation);
            this.$mode = tickerMode;
            this.$delayMillis = j;
            this.$initialDelayMillis = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$mode, this.$delayMillis, this.$initialDelayMillis, completion);
            anonymousClass3.p$ = (ProducerScope) obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Unit> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = this.p$;
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.$mode.ordinal()];
                if (i2 == 1) {
                    long j = this.$delayMillis;
                    long j2 = this.$initialDelayMillis;
                    SendChannel channel = producerScope.getChannel();
                    this.L$0 = producerScope;
                    this.label = 1;
                    if (TickerChannelsKt.fixedPeriodTicker(j, j2, channel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 2) {
                    long j3 = this.$delayMillis;
                    long j4 = this.$initialDelayMillis;
                    SendChannel channel2 = producerScope.getChannel();
                    this.L$0 = producerScope;
                    this.label = 2;
                    if (TickerChannelsKt.fixedDelayTicker(j3, j4, channel2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final ReceiveChannel<Unit> ticker(long j, long j2, CoroutineContext context, TickerMode mode) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(mode, "mode");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
        }
        if (!(j2 >= 0)) {
            throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j2 + " ms").toString());
        }
        return ProduceKt.produce(GlobalScope.INSTANCE, Dispatchers.getUnconfined().plus(context), 0, new AnonymousClass3(mode, j, j2, null));
    }

    /* JADX WARN: Path cross not found for [B:37:0x00ef, B:40:0x00fe], limit reached: 57 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x017a -> B:54:0x017d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static final /* synthetic */ Object fixedPeriodTicker(long j, long j2, SendChannel<? super Unit> sendChannel, Continuation<? super Unit> continuation) {
        C01421 c01421;
        SendChannel sendChannel2;
        long j3;
        long j4;
        Long lBoxLong;
        long jDelayToNanos;
        long j5;
        long j6;
        long j7;
        SendChannel sendChannel3;
        long j8;
        long jNanoTime;
        C01421 c014212;
        long j9;
        long jCoerceAtLeast;
        long jDelayNanosToMillis;
        long j10;
        Long lBoxLong2;
        Unit unit;
        long j11 = j2;
        if (continuation instanceof C01421) {
            c01421 = (C01421) continuation;
            if ((c01421.label & Integer.MIN_VALUE) != 0) {
                c01421.label -= Integer.MIN_VALUE;
            } else {
                c01421 = new C01421(continuation);
            }
        }
        Object obj = c01421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01421.label;
        int i2 = 2;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TimeSource timeSource = TimeSourceKt.getTimeSource();
            long jNanoTime2 = ((timeSource == null || (lBoxLong = Boxing.boxLong(timeSource.nanoTime())) == null) ? System.nanoTime() : lBoxLong.longValue()) + EventLoop_commonKt.delayToNanos(j2);
            c01421.J$0 = j;
            c01421.J$1 = j11;
            sendChannel2 = sendChannel;
            c01421.L$0 = sendChannel2;
            c01421.J$2 = jNanoTime2;
            c01421.label = 1;
            if (DelayKt.delay(j11, c01421) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j3 = jNanoTime2;
            j4 = j;
        } else if (i == 1) {
            long j12 = c01421.J$2;
            SendChannel sendChannel4 = (SendChannel) c01421.L$0;
            long j13 = c01421.J$1;
            j4 = c01421.J$0;
            ResultKt.throwOnFailure(obj);
            sendChannel2 = sendChannel4;
            j11 = j13;
            j3 = j12;
        } else if (i == 2) {
            j8 = c01421.J$3;
            j7 = c01421.J$2;
            sendChannel3 = (SendChannel) c01421.L$0;
            j6 = c01421.J$1;
            j5 = c01421.J$0;
            ResultKt.throwOnFailure(obj);
            TimeSource timeSource2 = TimeSourceKt.getTimeSource();
            jNanoTime = (timeSource2 != null || (lBoxLong2 = Boxing.boxLong(timeSource2.nanoTime())) == null) ? System.nanoTime() : lBoxLong2.longValue();
            c014212 = c01421;
            j9 = j7;
            jCoerceAtLeast = RangesKt.coerceAtLeast(j7 - jNanoTime, 0L);
            if (jCoerceAtLeast != 0) {
            }
            j3 = j9;
            jDelayNanosToMillis = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
            c014212.J$0 = j5;
            c014212.J$1 = j6;
            c014212.L$0 = sendChannel3;
            c014212.J$2 = j3;
            c014212.J$3 = j8;
            long j14 = j8;
            c014212.J$4 = jNanoTime;
            c014212.J$5 = jCoerceAtLeast;
            c014212.label = 4;
            if (DelayKt.delay(jDelayNanosToMillis, c014212) != coroutine_suspended) {
            }
        } else if (i == 3) {
            long j15 = c01421.J$6;
            long j16 = c01421.J$5;
            long j17 = c01421.J$4;
            long j18 = c01421.J$3;
            j3 = c01421.J$2;
            SendChannel sendChannel5 = (SendChannel) c01421.L$0;
            j6 = c01421.J$1;
            j5 = c01421.J$0;
            ResultKt.throwOnFailure(obj);
            sendChannel2 = sendChannel5;
            j10 = j18;
            j11 = j6;
            j4 = j5;
            i2 = 2;
            jDelayToNanos = j10;
            j7 = j3 + jDelayToNanos;
            unit = Unit.INSTANCE;
            c01421.J$0 = j4;
            c01421.J$1 = j11;
            c01421.L$0 = sendChannel2;
            c01421.J$2 = j7;
            c01421.J$3 = jDelayToNanos;
            c01421.label = i2;
            if (sendChannel2.send(unit, c01421) == coroutine_suspended) {
            }
        } else {
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j19 = c01421.J$5;
            long j20 = c01421.J$4;
            long j21 = c01421.J$3;
            j3 = c01421.J$2;
            sendChannel3 = (SendChannel) c01421.L$0;
            j6 = c01421.J$1;
            j5 = c01421.J$0;
            ResultKt.throwOnFailure(obj);
            long j22 = j21;
            sendChannel2 = sendChannel3;
            j10 = j22;
            j11 = j6;
            j4 = j5;
            i2 = 2;
            jDelayToNanos = j10;
            j7 = j3 + jDelayToNanos;
            unit = Unit.INSTANCE;
            c01421.J$0 = j4;
            c01421.J$1 = j11;
            c01421.L$0 = sendChannel2;
            c01421.J$2 = j7;
            c01421.J$3 = jDelayToNanos;
            c01421.label = i2;
            if (sendChannel2.send(unit, c01421) == coroutine_suspended) {
                return coroutine_suspended;
            }
            sendChannel3 = sendChannel2;
            long j23 = j11;
            j8 = jDelayToNanos;
            j5 = j4;
            j6 = j23;
            TimeSource timeSource22 = TimeSourceKt.getTimeSource();
            jNanoTime = (timeSource22 != null || (lBoxLong2 = Boxing.boxLong(timeSource22.nanoTime())) == null) ? System.nanoTime() : lBoxLong2.longValue();
            c014212 = c01421;
            j9 = j7;
            jCoerceAtLeast = RangesKt.coerceAtLeast(j7 - jNanoTime, 0L);
            if (jCoerceAtLeast != 0 && j8 != 0) {
                long j24 = j8 - ((jNanoTime - j9) % j8);
                long j25 = jNanoTime + j24;
                long jDelayNanosToMillis2 = EventLoop_commonKt.delayNanosToMillis(j24);
                c014212.J$0 = j5;
                c014212.J$1 = j6;
                c014212.L$0 = sendChannel3;
                c014212.J$2 = j25;
                c014212.J$3 = j8;
                c014212.J$4 = jNanoTime;
                c014212.J$5 = jCoerceAtLeast;
                c014212.J$6 = j24;
                c014212.label = 3;
                if (DelayKt.delay(jDelayNanosToMillis2, c014212) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c01421 = c014212;
                j3 = j25;
                sendChannel2 = sendChannel3;
                j10 = j8;
                j11 = j6;
                j4 = j5;
                i2 = 2;
                jDelayToNanos = j10;
                j7 = j3 + jDelayToNanos;
                unit = Unit.INSTANCE;
                c01421.J$0 = j4;
                c01421.J$1 = j11;
                c01421.L$0 = sendChannel2;
                c01421.J$2 = j7;
                c01421.J$3 = jDelayToNanos;
                c01421.label = i2;
                if (sendChannel2.send(unit, c01421) == coroutine_suspended) {
                }
            } else {
                j3 = j9;
                jDelayNanosToMillis = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                c014212.J$0 = j5;
                c014212.J$1 = j6;
                c014212.L$0 = sendChannel3;
                c014212.J$2 = j3;
                c014212.J$3 = j8;
                long j142 = j8;
                c014212.J$4 = jNanoTime;
                c014212.J$5 = jCoerceAtLeast;
                c014212.label = 4;
                if (DelayKt.delay(jDelayNanosToMillis, c014212) != coroutine_suspended) {
                    return coroutine_suspended;
                }
                j22 = j142;
                c01421 = c014212;
                sendChannel2 = sendChannel3;
                j10 = j22;
                j11 = j6;
                j4 = j5;
                i2 = 2;
                jDelayToNanos = j10;
                j7 = j3 + jDelayToNanos;
                unit = Unit.INSTANCE;
                c01421.J$0 = j4;
                c01421.J$1 = j11;
                c01421.L$0 = sendChannel2;
                c01421.J$2 = j7;
                c01421.J$3 = jDelayToNanos;
                c01421.label = i2;
                if (sendChannel2.send(unit, c01421) == coroutine_suspended) {
                }
            }
        }
        jDelayToNanos = EventLoop_commonKt.delayToNanos(j4);
        j7 = j3 + jDelayToNanos;
        unit = Unit.INSTANCE;
        c01421.J$0 = j4;
        c01421.J$1 = j11;
        c01421.L$0 = sendChannel2;
        c01421.J$2 = j7;
        c01421.J$3 = jDelayToNanos;
        c01421.label = i2;
        if (sendChannel2.send(unit, c01421) == coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0090 -> B:14:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static final /* synthetic */ Object fixedDelayTicker(long j, long j2, SendChannel<? super Unit> sendChannel, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        long j3;
        long j4;
        SendChannel<? super Unit> sendChannel2;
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
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.J$0 = j;
            anonymousClass1.J$1 = j2;
            anonymousClass1.L$0 = sendChannel;
            anonymousClass1.label = 1;
            if (DelayKt.delay(j2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            sendChannel = (SendChannel) anonymousClass1.L$0;
            j2 = anonymousClass1.J$1;
            j = anonymousClass1.J$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            sendChannel2 = (SendChannel) anonymousClass1.L$0;
            j4 = anonymousClass1.J$1;
            j3 = anonymousClass1.J$0;
            ResultKt.throwOnFailure(obj);
            anonymousClass1.J$0 = j3;
            anonymousClass1.J$1 = j4;
            anonymousClass1.L$0 = sendChannel2;
            anonymousClass1.label = 3;
            if (DelayKt.delay(j3, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            sendChannel = sendChannel2;
            j2 = j4;
            j = j3;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sendChannel2 = (SendChannel) anonymousClass1.L$0;
            j4 = anonymousClass1.J$1;
            j3 = anonymousClass1.J$0;
            ResultKt.throwOnFailure(obj);
            sendChannel = sendChannel2;
            j2 = j4;
            j = j3;
        }
        Unit unit = Unit.INSTANCE;
        anonymousClass1.J$0 = j;
        anonymousClass1.J$1 = j2;
        anonymousClass1.L$0 = sendChannel;
        anonymousClass1.label = 2;
        if (sendChannel.send(unit, anonymousClass1) != coroutine_suspended) {
            return coroutine_suspended;
        }
        long j5 = j;
        sendChannel2 = sendChannel;
        j4 = j2;
        j3 = j5;
        anonymousClass1.J$0 = j3;
        anonymousClass1.J$1 = j4;
        anonymousClass1.L$0 = sendChannel2;
        anonymousClass1.label = 3;
        if (DelayKt.delay(j3, anonymousClass1) == coroutine_suspended) {
        }
        sendChannel = sendChannel2;
        j2 = j4;
        j = j3;
        Unit unit2 = Unit.INSTANCE;
        anonymousClass1.J$0 = j;
        anonymousClass1.J$1 = j2;
        anonymousClass1.L$0 = sendChannel;
        anonymousClass1.label = 2;
        if (sendChannel.send(unit2, anonymousClass1) != coroutine_suspended) {
        }
    }
}
