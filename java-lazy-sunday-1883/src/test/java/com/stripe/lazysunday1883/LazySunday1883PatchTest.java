package com.stripe.lazysunday1883;

import com.stripe.StripeClient;
import com.stripe.exception.StripeException;
import com.stripe.lazysunday1883.params.ScriptParams;
import com.stripe.lazysunday1883.params.PatchedSubscriptionParams;
import com.stripe.net.ApiResource.RequestMethod;
import com.stripe.net.StripeResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class LazySunday1883PatchTest {
  private StripeClient client;
  private StripeResponse respObj;
  private StripeResponse respArray;

  @BeforeEach
  void setUp() {
    client = Mockito.mock(StripeClient.class);
    respObj = Mockito.mock(StripeResponse.class);
    when(respObj.body()).thenReturn("{}");
    respArray = Mockito.mock(StripeResponse.class);
    when(respArray.body()).thenReturn("[]");
  }

  @Test
  void canInitializeWithClient() {
    LazySunday1883Patch patch = new LazySunday1883Patch(client);
    assertNotNull(patch);
  }

  @Test
  void scriptServiceExistsAndHasMethods() throws StripeException {
    LazySunday1883Patch patch = new LazySunday1883Patch(client);
    assertNotNull(patch.script);

    // Default: any rawRequest returns an object
    when(client.rawRequest(any(), anyString(), anyString(), any())).thenReturn(respObj);
    // Specific: list endpoint returns array
    when(client.rawRequest(eq(RequestMethod.GET), eq("/v2/core/script"), anyString(), any())).thenReturn(respArray);

    assertDoesNotThrow(() -> {
      patch.script.create(new ScriptParams.Create());
      patch.script.update("sc_123", new ScriptParams.Update());
      patch.script.retrieve("sc_123");
      patch.script.list();
    });
  }

  @Test
  void scriptCreateCallsRawRequest() throws StripeException {
    LazySunday1883Patch patch = new LazySunday1883Patch(client);
    when(client.rawRequest(any(), anyString(), anyString(), any())).thenReturn(respObj);
    ScriptParams.Create params = new ScriptParams.Create();
    params.name = "Test Script";
    params.enabled = true;

    patch.script.create(params);

    verify(client, times(1)).rawRequest(eq(RequestMethod.POST), eq("/v2/core/script"), anyString(), any());
  }

  @Test
  void subscriptionServiceExistsAndHasMethods() throws StripeException {
    LazySunday1883Patch patch = new LazySunday1883Patch(client);
    assertNotNull(patch.subscription);

    // Default: any rawRequest returns an object
    when(client.rawRequest(any(), anyString(), anyString(), any())).thenReturn(respObj);
    // Specific: list endpoint returns array
    when(client.rawRequest(eq(RequestMethod.GET), eq("/v1/billing/subscriptions"), anyString(), any())).thenReturn(respArray);

    assertDoesNotThrow(() -> {
      PatchedSubscriptionParams.Create create = new PatchedSubscriptionParams.Create();
      patch.subscription.create(create);
      PatchedSubscriptionParams.Update update = new PatchedSubscriptionParams.Update();
      patch.subscription.update("sub_123", update);
      patch.subscription.retrieve("sub_123");
      patch.subscription.list();
      patch.subscription.cancel("sub_123");
    });
  }

  @Test
  void subscriptionCreateCallsRawRequest() throws StripeException {
    LazySunday1883Patch patch = new LazySunday1883Patch(client);
    when(client.rawRequest(any(), anyString(), anyString(), any())).thenReturn(respObj);

    PatchedSubscriptionParams.Create params = new PatchedSubscriptionParams.Create();
    patch.subscription.create(params);

    verify(client, times(1)).rawRequest(eq(RequestMethod.POST), eq("/v1/billing/subscriptions"), anyString(), any());
  }
}
