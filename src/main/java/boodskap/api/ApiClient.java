// SPDX-License-Identifier: Apache-2.0
// Generated from the API's OpenAPI document by sdks/tools/generate-java.mjs. Do not edit: run `pnpm sdks:generate`.
package boodskap.api;

import boodskap.LimitException;
import boodskap.ProblemException;
import java.time.Duration;
import java.util.Map;

/**
 * The whole public API, one method for each thing it does, for a person or an API key.
 *
 * <p>{@code new ApiClient(apiAddress, key)}: the address is the part of your Space address before
 * {@code /v1}. An answer is JSON as {@link boodskap.Json} reads it; a problem is a {@link ProblemException}
 * with its status, type, title, detail and meter.
 */
public final class ApiClient extends ApiCaller {
    /** The API's version this client was written from. */
    public static final String API_VERSION = "2026-12-08";
    /** How many operations it has. */
    public static final int OPERATIONS = 392;

    public ApiClient(String apiAddress, String bearer) {
        super(apiAddress, bearer);
    }

    public ApiClient(String apiAddress, String bearer, Duration timeout) {
        super(apiAddress, bearer, timeout);
    }

    /**
     * The ways to sign in.
     *
     * <p>{@code GET /v1/auth/methods}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AuthMethods() {
        return call("GET", "/v1/auth/methods", new String[] {}, null, null);
    }

    /**
     * The Space your next agent is for.
     *
     * <p>{@code GET /v1/account/agent-space}
     * @param query may be null; by name: {@code signIn} (needed)
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountAgentspace(Map<String, ?> query) {
        return call("GET", "/v1/account/agent-space", new String[] {}, query, null);
    }

    /**
     * Say which Space your next agent is for.
     *
     * <p>{@code POST /v1/account/agent-space}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountAgentspace(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/agent-space", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Your name and picture.
     *
     * <p>{@code GET /v1/account/profile}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountProfile() {
        return call("GET", "/v1/account/profile", new String[] {}, null, null);
    }

    /**
     * Change your name and picture.
     *
     * <p>{@code PATCH /v1/account/profile}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1AccountProfile(Object body) {
        return call("PATCH", "/v1/account/profile", new String[] {}, null, body);
    }

    /**
     * The ways you can sign in.
     *
     * <p>{@code GET /v1/account/sign-in}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountSignin() {
        return call("GET", "/v1/account/sign-in", new String[] {}, null, null);
    }

    /**
     * The terms you agreed to.
     *
     * <p>{@code GET /v1/account/terms}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountTerms() {
        return call("GET", "/v1/account/terms", new String[] {}, null, null);
    }

    /**
     * Agree to the terms as they are now.
     *
     * <p>{@code POST /v1/account/terms}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountTerms(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/terms", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Your phone number for text messages.
     *
     * <p>{@code GET /v1/account/phone}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountPhone() {
        return call("GET", "/v1/account/phone", new String[] {}, null, null);
    }

    /**
     * Add or change your phone number.
     *
     * <p>{@code POST /v1/account/phone}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountPhone(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/phone", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Take your phone number away.
     *
     * <p>{@code DELETE /v1/account/phone}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1AccountPhone() {
        return call("DELETE", "/v1/account/phone", new String[] {}, null, null);
    }

    /**
     * Type in the code that was sent to your phone.
     *
     * <p>{@code POST /v1/account/phone/check}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountPhoneCheck(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/phone/check", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The agents you allowed.
     *
     * <p>{@code GET /v1/account/agents}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountAgents() {
        return call("GET", "/v1/account/agents", new String[] {}, null, null);
    }

    /**
     * Take back what an agent was allowed.
     *
     * <p>{@code DELETE /v1/account/agents/{id}}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1AccountAgentsId(String id, Map<String, ?> query) {
        return call("DELETE", "/v1/account/agents/{id}", new String[] {id}, query, null);
    }

    /**
     * This API, as an OpenAPI 3.1 document.
     *
     * <p>{@code GET /v1/openapi.json}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1Openapijson() {
        return call("GET", "/v1/openapi.json", new String[] {}, null, null);
    }

    /**
     * What this API streams, as an AsyncAPI 3.0 document.
     *
     * <p>{@code GET /v1/asyncapi.json}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1Asyncapijson() {
        return call("GET", "/v1/asyncapi.json", new String[] {}, null, null);
    }

    /**
     * List the account's Spaces, or the Spaces the person joined.
     *
     * <p>{@code GET /v1/spaces}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code joined}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1Spaces(Map<String, ?> query) {
        return call("GET", "/v1/spaces", new String[] {}, query, null);
    }

    /**
     * Create a Space.
     *
     * <p>{@code POST /v1/spaces}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1Spaces(Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Start with no account: a Space that lasts 24 hours.
     *
     * <p>{@code POST /v1/guests}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1Guests(Object body, String idempotencyKey) {
        return call("POST", "/v1/guests", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Keep a Space that was started with no account.
     *
     * <p>{@code POST /v1/guests/keep}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1GuestsKeep(Object body, String idempotencyKey) {
        return call("POST", "/v1/guests/keep", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a Space.
     *
     * <p>{@code GET /v1/spaces/{key}}, scope {@code space:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKey(String key) {
        return call("GET", "/v1/spaces/{key}", new String[] {key}, null, null);
    }

    /**
     * Change a Space: its name, or the field that names its Things.
     *
     * <p>{@code PATCH /v1/spaces/{key}}, scope {@code space:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKey(String key, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}", new String[] {key}, null, body, "If-Match", ifMatch);
    }

    /**
     * Which Space a host name belongs to.
     *
     * <p>{@code GET /v1/resolve}
     * @param query may be null; by name: {@code host} (needed)
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1Resolve(Map<String, ?> query) {
        return call("GET", "/v1/resolve", new String[] {}, query, null);
    }

    /**
     * List your domains.
     *
     * <p>{@code GET /v1/spaces/{key}/domains}, scope {@code domains:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyDomains(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/domains", new String[] {key}, query, null);
    }

    /**
     * Add your own domain.
     *
     * <p>{@code POST /v1/spaces/{key}/domains}, scope {@code domains:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyDomains(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/domains", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a domain.
     *
     * <p>{@code GET /v1/spaces/{key}/domains/{id}}, scope {@code domains:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyDomainsId(String key, String id) {
        return call("GET", "/v1/spaces/{key}/domains/{id}", new String[] {key, id}, null, null);
    }

    /**
     * Point a domain at one Page or one Board, or back at the Space.
     *
     * <p>{@code PATCH /v1/spaces/{key}/domains/{id}}, scope {@code domains:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyDomainsId(String key, String id, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/domains/{id}", new String[] {key, id}, null, body, "If-Match", ifMatch);
    }

    /**
     * Remove a domain.
     *
     * <p>{@code DELETE /v1/spaces/{key}/domains/{id}}, scope {@code domains:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyDomainsId(String key, String id, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/domains/{id}", new String[] {key, id}, query, null, "If-Match", ifMatch);
    }

    /**
     * Check a domain's DNS now.
     *
     * <p>{@code POST /v1/spaces/{key}/domains/{id}/verify}, scope {@code domains:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyDomainsIdVerify(String key, String id, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/domains/{id}/verify", new String[] {key, id}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List a Thing's commands, or (as the Thing) take the ones that wait.
     *
     * <p>{@code GET /v1/spaces/{key}/things/{thing}/commands}, scope {@code commands:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code after}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThingsThingCommands(String key, String thing, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/things/{thing}/commands", new String[] {key, thing}, query, null);
    }

    /**
     * Send a command to a Thing.
     *
     * <p>{@code POST /v1/spaces/{key}/things/{thing}/commands}, scope {@code commands:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyThingsThingCommands(String key, String thing, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/things/{thing}/commands", new String[] {key, thing}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List the Space's commands, or (as a Thing) take the ones that wait for it.
     *
     * <p>{@code GET /v1/spaces/{key}/commands}, scope {@code commands:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code after}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyCommands(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/commands", new String[] {key}, query, null);
    }

    /**
     * The Thing says it did the command (by token alone).
     *
     * <p>{@code POST /v1/spaces/{key}/commands/{command}/ack}, scope {@code messages:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyCommandsCommandAck(String key, String command, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/commands/{command}/ack", new String[] {key, command}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a command.
     *
     * <p>{@code GET /v1/spaces/{key}/things/{thing}/commands/{command}}, scope {@code commands:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThingsThingCommandsCommand(String key, String thing, String command) {
        return call("GET", "/v1/spaces/{key}/things/{thing}/commands/{command}", new String[] {key, thing, command}, null, null);
    }

    /**
     * Take a command back before it is sent.
     *
     * <p>{@code DELETE /v1/spaces/{key}/things/{thing}/commands/{command}}, scope {@code commands:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyThingsThingCommandsCommand(String key, String thing, String command, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/things/{thing}/commands/{command}", new String[] {key, thing, command}, query, null);
    }

    /**
     * The Thing says it did the command.
     *
     * <p>{@code POST /v1/spaces/{key}/things/{thing}/commands/{command}/ack}, scope {@code messages:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyThingsThingCommandsCommandAck(String key, String thing, String command, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/things/{thing}/commands/{command}/ack", new String[] {key, thing, command}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List a Space's latest messages.
     *
     * <p>{@code GET /v1/spaces/{key}/messages}, scope {@code messages:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code thing}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyMessages(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/messages", new String[] {key}, query, null);
    }

    /**
     * Send a message from a Thing.
     *
     * <p>{@code POST /v1/spaces/{key}/messages}, scope {@code messages:write}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param query may be null; by name: {@code thing}
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyMessages(String key, Object body, Map<String, ?> query, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/messages", new String[] {key}, query, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * What your account has used this month, across all its Spaces.
     *
     * <p>{@code GET /v1/account/usage}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountUsage() {
        return call("GET", "/v1/account/usage", new String[] {}, null, null);
    }

    /**
     * What the account has used this month.
     *
     * <p>{@code GET /v1/spaces/{key}/usage}, scope {@code usage:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyUsage(String key) {
        return call("GET", "/v1/spaces/{key}/usage", new String[] {key}, null, null);
    }

    /**
     * List Things.
     *
     * <p>{@code GET /v1/spaces/{key}/things}, scope {@code things:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code kind}, {@code tag}, {@code group}, {@code online}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThings(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/things", new String[] {key}, query, null);
    }

    /**
     * Add a Thing and get its token.
     *
     * <p>{@code POST /v1/spaces/{key}/things}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyThings(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/things", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Give a Thing a new token.
     *
     * <p>{@code POST /v1/spaces/{key}/things/{thing}/token}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyThingsThingToken(String key, String thing, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/things/{thing}/token", new String[] {key, thing}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a Thing.
     *
     * <p>{@code GET /v1/spaces/{key}/things/{thing}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThingsThing(String key, String thing) {
        return call("GET", "/v1/spaces/{key}/things/{thing}", new String[] {key, thing}, null, null);
    }

    /**
     * Change a Thing: its friendly name, its kind, its tags.
     *
     * <p>{@code PATCH /v1/spaces/{key}/things/{thing}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyThingsThing(String key, String thing, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/things/{thing}", new String[] {key, thing}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a Thing.
     *
     * <p>{@code DELETE /v1/spaces/{key}/things/{thing}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyThingsThing(String key, String thing, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/things/{thing}", new String[] {key, thing}, query, null, "If-Match", ifMatch);
    }

    /**
     * List kinds.
     *
     * <p>{@code GET /v1/spaces/{key}/kinds}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyKinds(String key) {
        return call("GET", "/v1/spaces/{key}/kinds", new String[] {key}, null, null);
    }

    /**
     * Make a kind, from a Thing or from a list of Signals.
     *
     * <p>{@code POST /v1/spaces/{key}/kinds}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyKinds(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/kinds", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a kind.
     *
     * <p>{@code GET /v1/spaces/{key}/kinds/{kind}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyKindsKind(String key, String kind) {
        return call("GET", "/v1/spaces/{key}/kinds/{kind}", new String[] {key, kind}, null, null);
    }

    /**
     * Change a kind.
     *
     * <p>{@code PATCH /v1/spaces/{key}/kinds/{kind}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyKindsKind(String key, String kind, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/kinds/{kind}", new String[] {key, kind}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a kind.
     *
     * <p>{@code DELETE /v1/spaces/{key}/kinds/{kind}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyKindsKind(String key, String kind, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/kinds/{kind}", new String[] {key, kind}, query, null, "If-Match", ifMatch);
    }

    /**
     * List groups.
     *
     * <p>{@code GET /v1/spaces/{key}/groups}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyGroups(String key) {
        return call("GET", "/v1/spaces/{key}/groups", new String[] {key}, null, null);
    }

    /**
     * Save a group: a way to find Things.
     *
     * <p>{@code POST /v1/spaces/{key}/groups}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyGroups(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/groups", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a group.
     *
     * <p>{@code GET /v1/spaces/{key}/groups/{group}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyGroupsGroup(String key, String group) {
        return call("GET", "/v1/spaces/{key}/groups/{group}", new String[] {key, group}, null, null);
    }

    /**
     * Change a group.
     *
     * <p>{@code PATCH /v1/spaces/{key}/groups/{group}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyGroupsGroup(String key, String group, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/groups/{group}", new String[] {key, group}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a group.
     *
     * <p>{@code DELETE /v1/spaces/{key}/groups/{group}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyGroupsGroup(String key, String group, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/groups/{group}", new String[] {key, group}, query, null, "If-Match", ifMatch);
    }

    /**
     * What was done to a group lately, and how far each is.
     *
     * <p>{@code GET /v1/spaces/{key}/groups/{group}/actions}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyGroupsGroupActions(String key, String group) {
        return call("GET", "/v1/spaces/{key}/groups/{group}/actions", new String[] {key, group}, null, null);
    }

    /**
     * Do something to every Thing of a group.
     *
     * <p>{@code POST /v1/spaces/{key}/groups/{group}/actions}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param query may be null; by name: {@code dry_run}
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyGroupsGroupActions(String key, String group, Object body, Map<String, ?> query, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/groups/{group}/actions", new String[] {key, group}, query, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * How far something done to a group is.
     *
     * <p>{@code GET /v1/spaces/{key}/groups/{group}/actions/{action}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyGroupsGroupActionsAction(String key, String group, String action) {
        return call("GET", "/v1/spaces/{key}/groups/{group}/actions/{action}", new String[] {key, group, action}, null, null);
    }

    /**
     * List a Space's Signals.
     *
     * <p>{@code GET /v1/spaces/{key}/signals}, scope {@code things:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeySignals(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/signals", new String[] {key}, query, null);
    }

    /**
     * List a Thing's Signals with their newest values.
     *
     * <p>{@code GET /v1/spaces/{key}/things/{thing}/signals}, scope {@code things:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThingsThingSignals(String key, String thing, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/things/{thing}/signals", new String[] {key, thing}, query, null);
    }

    /**
     * Give a Signal a friendly name or a unit.
     *
     * <p>{@code PATCH /v1/spaces/{key}/things/{thing}/signals/{signal}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyThingsThingSignalsSignal(String key, String thing, String signal, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/things/{thing}/signals/{signal}", new String[] {key, thing, signal}, null, body, "If-Match", ifMatch);
    }

    /**
     * A Signal's values over time.
     *
     * <p>{@code GET /v1/spaces/{key}/things/{thing}/signals/{signal}/values}, scope {@code things:read}
     * @param query may be null; by name: {@code from}, {@code to}, {@code every}, {@code limit}, {@code cursor}, {@code tz}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThingsThingSignalsSignalValues(String key, String thing, String signal, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/things/{thing}/signals/{signal}/values", new String[] {key, thing, signal}, query, null);
    }

    /**
     * Watch a Space live (Server-Sent Events; the same path is a WebSocket).
     *
     * <p>{@code GET /v1/spaces/{key}/live}, scope {@code things:read}
     * @param query may be null; by name: {@code thing}, {@code signal}, {@code messages}, {@code since}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyLive(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/live", new String[] {key}, query, null);
    }

    /**
     * Your favourite Boards and Things here.
     *
     * <p>{@code GET /v1/spaces/{key}/favourites}, scope {@code boards:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFavourites(String key) {
        return call("GET", "/v1/spaces/{key}/favourites", new String[] {key}, null, null);
    }

    /**
     * Keep a Board or a Thing as a favourite.
     *
     * <p>{@code POST /v1/spaces/{key}/favourites}, scope {@code boards:read}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyFavourites(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/favourites", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Let a favourite go.
     *
     * <p>{@code DELETE /v1/spaces/{key}/favourites/{kind}/{target}}, scope {@code boards:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyFavouritesKindTarget(String key, String kind, String target) {
        return call("DELETE", "/v1/spaces/{key}/favourites/{kind}/{target}", new String[] {key, kind, target}, null, null);
    }

    /**
     * List Boards.
     *
     * <p>{@code GET /v1/spaces/{key}/boards}, scope {@code boards:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyBoards(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/boards", new String[] {key}, query, null);
    }

    /**
     * Make a Board.
     *
     * <p>{@code POST /v1/spaces/{key}/boards}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyBoards(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/boards", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a Board.
     *
     * <p>{@code GET /v1/spaces/{key}/boards/{board}}, scope {@code boards:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyBoardsBoard(String key, String board) {
        return call("GET", "/v1/spaces/{key}/boards/{board}", new String[] {key, board}, null, null);
    }

    /**
     * Rename a Board or change its blocks.
     *
     * <p>{@code PATCH /v1/spaces/{key}/boards/{board}}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyBoardsBoard(String key, String board, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/boards/{board}", new String[] {key, board}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a Board.
     *
     * <p>{@code DELETE /v1/spaces/{key}/boards/{board}}, scope {@code boards:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyBoardsBoard(String key, String board, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/boards/{board}", new String[] {key, board}, query, null, "If-Match", ifMatch);
    }

    /**
     * The history of a Board.
     *
     * <p>{@code GET /v1/spaces/{key}/boards/{board}/versions}, scope {@code boards:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyBoardsBoardVersions(String key, String board, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/boards/{board}/versions", new String[] {key, board}, query, null);
    }

    /**
     * Go back to a version of a Board.
     *
     * <p>{@code POST /v1/spaces/{key}/boards/{board}/versions/{number}/restore}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyBoardsBoardVersionsNumberRestore(String key, String board, String number, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/boards/{board}/versions/{number}/restore", new String[] {key, board, number}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Whether a Board is shared, and its link.
     *
     * <p>{@code GET /v1/spaces/{key}/boards/{board}/share}, scope {@code boards:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyBoardsBoardShare(String key, String board) {
        return call("GET", "/v1/spaces/{key}/boards/{board}/share", new String[] {key, board}, null, null);
    }

    /**
     * Share a Board with a link, stop sharing it, or make a new link.
     *
     * <p>{@code PATCH /v1/spaces/{key}/boards/{board}/share}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyBoardsBoardShare(String key, String board, Object body) {
        return call("PATCH", "/v1/spaces/{key}/boards/{board}/share", new String[] {key, board}, null, body);
    }

    /**
     * Who looked at a shared Board.
     *
     * <p>{@code GET /v1/spaces/{key}/boards/{board}/share/visits}, scope {@code boards:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyBoardsBoardShareVisits(String key, String board, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/boards/{board}/share/visits", new String[] {key, board}, query, null);
    }

    /**
     * Stop a kind of email (no account needed).
     *
     * <p>{@code POST /v1/mail/stop}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1MailStop(Object body, String idempotencyKey) {
        return call("POST", "/v1/mail/stop", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Take or snooze an alert from a chat (no account needed).
     *
     * <p>{@code POST /v1/chat/press}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1ChatPress(Object body, String idempotencyKey) {
        return call("POST", "/v1/chat/press", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Open a shared Board (no account needed).
     *
     * <p>{@code POST /v1/shared/watch}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SharedWatch(Object body, String idempotencyKey) {
        return call("POST", "/v1/shared/watch", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List Pages.
     *
     * <p>{@code GET /v1/spaces/{key}/pages}, scope {@code pages:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyPages(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/pages", new String[] {key}, query, null);
    }

    /**
     * Make a Page.
     *
     * <p>{@code POST /v1/spaces/{key}/pages}, scope {@code pages:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyPages(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/pages", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a Page.
     *
     * <p>{@code GET /v1/spaces/{key}/pages/{page}}, scope {@code pages:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyPagesPage(String key, String page) {
        return call("GET", "/v1/spaces/{key}/pages/{page}", new String[] {key, page}, null, null);
    }

    /**
     * Rename a Page, move it, or change its sections.
     *
     * <p>{@code PATCH /v1/spaces/{key}/pages/{page}}, scope {@code pages:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyPagesPage(String key, String page, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/pages/{page}", new String[] {key, page}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a Page.
     *
     * <p>{@code DELETE /v1/spaces/{key}/pages/{page}}, scope {@code pages:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyPagesPage(String key, String page, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/pages/{page}", new String[] {key, page}, query, null, "If-Match", ifMatch);
    }

    /**
     * Publish a Page, or take it down.
     *
     * <p>{@code POST /v1/spaces/{key}/pages/{page}/publish}, scope {@code pages:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyPagesPagePublish(String key, String page, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/pages/{page}/publish", new String[] {key, page}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The history of a Page.
     *
     * <p>{@code GET /v1/spaces/{key}/pages/{page}/versions}, scope {@code pages:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyPagesPageVersions(String key, String page, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/pages/{page}/versions", new String[] {key, page}, query, null);
    }

    /**
     * Go back to a version of a Page.
     *
     * <p>{@code POST /v1/spaces/{key}/pages/{page}/versions/{number}/restore}, scope {@code pages:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyPagesPageVersionsNumberRestore(String key, String page, String number, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/pages/{page}/versions/{number}/restore", new String[] {key, page, number}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Open a published Page (no account needed).
     *
     * <p>{@code POST /v1/pages/open}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesOpen(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/open", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List the Space's tables.
     *
     * <p>{@code GET /v1/spaces/{key}/tables}, scope {@code records:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyTables(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/tables", new String[] {key}, query, null);
    }

    /**
     * Make a table of records.
     *
     * <p>{@code POST /v1/spaces/{key}/tables}, scope {@code records:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyTables(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/tables", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a table.
     *
     * <p>{@code GET /v1/spaces/{key}/tables/{table}}, scope {@code records:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyTablesTable(String key, String table) {
        return call("GET", "/v1/spaces/{key}/tables/{table}", new String[] {key, table}, null, null);
    }

    /**
     * Rename a table or change its columns.
     *
     * <p>{@code PATCH /v1/spaces/{key}/tables/{table}}, scope {@code records:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyTablesTable(String key, String table, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/tables/{table}", new String[] {key, table}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a table and every record in it.
     *
     * <p>{@code DELETE /v1/spaces/{key}/tables/{table}}, scope {@code records:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyTablesTable(String key, String table, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/tables/{table}", new String[] {key, table}, query, null, "If-Match", ifMatch);
    }

    /**
     * List a table's records.
     *
     * <p>{@code GET /v1/spaces/{key}/tables/{table}/records}, scope {@code records:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyTablesTableRecords(String key, String table, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/tables/{table}/records", new String[] {key, table}, query, null);
    }

    /**
     * Add a record to a table.
     *
     * <p>{@code POST /v1/spaces/{key}/tables/{table}/records}, scope {@code records:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyTablesTableRecords(String key, String table, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/tables/{table}/records", new String[] {key, table}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a record.
     *
     * <p>{@code GET /v1/spaces/{key}/tables/{table}/records/{record}}, scope {@code records:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyTablesTableRecordsRecord(String key, String table, String record) {
        return call("GET", "/v1/spaces/{key}/tables/{table}/records/{record}", new String[] {key, table, record}, null, null);
    }

    /**
     * Change a record.
     *
     * <p>{@code PATCH /v1/spaces/{key}/tables/{table}/records/{record}}, scope {@code records:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyTablesTableRecordsRecord(String key, String table, String record, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/tables/{table}/records/{record}", new String[] {key, table, record}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a record.
     *
     * <p>{@code DELETE /v1/spaces/{key}/tables/{table}/records/{record}}, scope {@code records:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyTablesTableRecordsRecord(String key, String table, String record, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/tables/{table}/records/{record}", new String[] {key, table, record}, query, null, "If-Match", ifMatch);
    }

    /**
     * List the Space's files.
     *
     * <p>{@code GET /v1/spaces/{key}/files}, scope {@code files:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFiles(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/files", new String[] {key}, query, null);
    }

    /**
     * Keep a file.
     *
     * <p>{@code POST /v1/spaces/{key}/files}, scope {@code files:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyFiles(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/files", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a file's name, kind and size.
     *
     * <p>{@code GET /v1/spaces/{key}/files/{file}}, scope {@code files:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFilesFile(String key, String file) {
        return call("GET", "/v1/spaces/{key}/files/{file}", new String[] {key, file}, null, null);
    }

    /**
     * Delete a file.
     *
     * <p>{@code DELETE /v1/spaces/{key}/files/{file}}, scope {@code files:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyFilesFile(String key, String file, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/files/{file}", new String[] {key, file}, query, null);
    }

    /**
     * Get a file's bytes.
     *
     * <p>{@code GET /v1/spaces/{key}/files/{file}/content}, scope {@code files:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFilesFileContent(String key, String file) {
        return call("GET", "/v1/spaces/{key}/files/{file}/content", new String[] {key, file}, null, null);
    }

    /**
     * What you may do as staff.
     *
     * <p>{@code GET /v1/staff/me}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffMe() {
        return call("GET", "/v1/staff/me", new String[] {}, null, null);
    }

    /**
     * How the whole place is doing.
     *
     * <p>{@code GET /v1/staff/pulse}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffPulse() {
        return call("GET", "/v1/staff/pulse", new String[] {}, null, null);
    }

    /**
     * Find an account or a Space.
     *
     * <p>{@code GET /v1/staff/find}
     * @param query may be null; by name: {@code q} (needed)
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffFind(Map<String, ?> query) {
        return call("GET", "/v1/staff/find", new String[] {}, query, null);
    }

    /**
     * One account: its plan, usage, Spaces, changed limits and what staff did.
     *
     * <p>{@code GET /v1/staff/accounts/{account}}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffAccountsAccount(String account) {
        return call("GET", "/v1/staff/accounts/{account}", new String[] {account}, null, null);
    }

    /**
     * Raise or lower one account's limit for a time.
     *
     * <p>{@code POST /v1/staff/accounts/{account}/overrides}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffAccountsAccountOverrides(String account, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/accounts/{account}/overrides", new String[] {account}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * End a changed limit now.
     *
     * <p>{@code POST /v1/staff/overrides/{override}/end}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffOverridesOverrideEnd(String override, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/overrides/{override}/end", new String[] {override}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Look inside a Space, with a reason.
     *
     * <p>{@code POST /v1/staff/spaces/{space}/look}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffSpacesSpaceLook(String space, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/spaces/{space}/look", new String[] {space}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The plans as they are, and the changes planned for them.
     *
     * <p>{@code GET /v1/staff/plans}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffPlans() {
        return call("GET", "/v1/staff/plans", new String[] {}, null, null);
    }

    /**
     * Before changing a plan: who would be above the new limits.
     *
     * <p>{@code POST /v1/staff/plans/{plan}/preview}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffPlansPlanPreview(String plan, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/plans/{plan}/preview", new String[] {plan}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Change what a plan allows, from a time on.
     *
     * <p>{@code POST /v1/staff/plans/{plan}/changes}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffPlansPlanChanges(String plan, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/plans/{plan}/changes", new String[] {plan}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Take back a planned change to a plan.
     *
     * <p>{@code POST /v1/staff/plan-changes/{change}/cancel}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffPlanchangesChangeCancel(String change, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/plan-changes/{change}/cancel", new String[] {change}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Who is staff.
     *
     * <p>{@code GET /v1/staff/people}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffPeople() {
        return call("GET", "/v1/staff/people", new String[] {}, null, null);
    }

    /**
     * Add a staff member, change what one may do, or remove one.
     *
     * <p>{@code POST /v1/staff/people}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffPeople(Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/people", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * What staff did lately.
     *
     * <p>{@code GET /v1/staff/actions}
     * @param query may be null; by name: {@code limit}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffActions(Map<String, ?> query) {
        return call("GET", "/v1/staff/actions", new String[] {}, query, null);
    }

    /**
     * What there is to look at: signs, hidden Pages and Boards, paused accounts, reports.
     *
     * <p>{@code GET /v1/staff/misuse}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffMisuse() {
        return call("GET", "/v1/staff/misuse", new String[] {}, null, null);
    }

    /**
     * Write a note on the status page.
     *
     * <p>{@code POST /v1/staff/status/note}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffStatusNote(Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/status/note", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Tell us something.
     *
     * <p>{@code POST /v1/feedback}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1Feedback(Object body, String idempotencyKey) {
        return call("POST", "/v1/feedback", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Say whether a docs page helped (no account needed).
     *
     * <p>{@code POST /v1/docs/helped}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1DocsHelped(Object body, String idempotencyKey) {
        return call("POST", "/v1/docs/helped", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * What people told us.
     *
     * <p>{@code GET /v1/staff/feedback}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffFeedback() {
        return call("GET", "/v1/staff/feedback", new String[] {}, null, null);
    }

    /**
     * The screenshot someone sent with what they told us.
     *
     * <p>{@code GET /v1/staff/feedback/{feedback}/shot}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffFeedbackFeedbackShot(String feedback) {
        return call("GET", "/v1/staff/feedback/{feedback}/shot", new String[] {feedback}, null, null);
    }

    /**
     * Answer what someone told us.
     *
     * <p>{@code POST /v1/staff/feedback/{feedback}/answer}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffFeedbackFeedbackAnswer(String feedback, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/feedback/{feedback}/answer", new String[] {feedback}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Which docs pages helped.
     *
     * <p>{@code GET /v1/staff/docs}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffDocs() {
        return call("GET", "/v1/staff/docs", new String[] {}, null, null);
    }

    /**
     * The first hour, for everyone.
     *
     * <p>{@code GET /v1/staff/funnel}
     * @param query may be null; by name: {@code days}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffFunnel(Map<String, ?> query) {
        return call("GET", "/v1/staff/funnel", new String[] {}, query, null);
    }

    /**
     * Pause an account.
     *
     * <p>{@code POST /v1/staff/accounts/{account}/pause}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffAccountsAccountPause(String account, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/accounts/{account}/pause", new String[] {account}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Hide a Page or a shared Board while it is checked.
     *
     * <p>{@code POST /v1/staff/spaces/{space}/hide}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffSpacesSpaceHide(String space, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/spaces/{space}/hide", new String[] {space}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Set a paused account going again.
     *
     * <p>{@code POST /v1/staff/accounts/{account}/unpause}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffAccountsAccountUnpause(String account, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/accounts/{account}/unpause", new String[] {account}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Show a hidden Page or Board again.
     *
     * <p>{@code POST /v1/staff/spaces/{space}/show-again}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffSpacesSpaceShowagain(String space, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/spaces/{space}/show-again", new String[] {space}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Take back a claimed name.
     *
     * <p>{@code POST /v1/staff/spaces/{space}/take-name}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffSpacesSpaceTakename(String space, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/spaces/{space}/take-name", new String[] {space}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Report a Page or a shared Board (no account needed).
     *
     * <p>{@code POST /v1/shared/report}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SharedReport(Object body, String idempotencyKey) {
        return call("POST", "/v1/shared/report", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Send someone a code to sign in on a Space's address.
     *
     * <p>{@code POST /v1/pages/sign-in}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesSignin(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/sign-in", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Sign in with the code that was emailed.
     *
     * <p>{@code POST /v1/pages/sign-in/verify}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesSigninVerify(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/sign-in/verify", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * How visitors may sign in on this Space's Pages.
     *
     * <p>{@code GET /v1/spaces/{key}/page-sign-in}, scope {@code pages:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyPagesignin(String key) {
        return call("GET", "/v1/spaces/{key}/page-sign-in", new String[] {key}, null, null);
    }

    /**
     * Switch Google and Microsoft on or off for this Space's Pages.
     *
     * <p>{@code PATCH /v1/spaces/{key}/page-sign-in}, scope {@code pages:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyPagesignin(String key, Object body) {
        return call("PATCH", "/v1/spaces/{key}/page-sign-in", new String[] {key}, null, body);
    }

    /**
     * The ways a visitor may sign in on a Space's address.
     *
     * <p>{@code POST /v1/pages/sign-in/ways}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesSigninWays(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/sign-in/ways", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Begin signing in on a Space's address with Google or Microsoft.
     *
     * <p>{@code POST /v1/pages/sign-in/provider/start}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesSigninProviderStart(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/sign-in/provider/start", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The provider sent the visitor back: where they go next.
     *
     * <p>{@code POST /v1/pages/sign-in/provider/finish}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesSigninProviderFinish(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/sign-in/provider/finish", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Sign in on a Space's address with the code a provider sign-in ended with.
     *
     * <p>{@code POST /v1/pages/sign-in/provider/claim}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesSigninProviderClaim(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/sign-in/provider/claim", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Sign out on a Space's address.
     *
     * <p>{@code POST /v1/pages/sign-out}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesSignout(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/sign-out", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Who is signed in on a Space's address, and the Things they claimed.
     *
     * <p>{@code POST /v1/pages/me}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesMe(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/me", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Claim a Thing with the code printed for it.
     *
     * <p>{@code POST /v1/pages/claim}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesClaim(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/claim", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Send a form of a published Page.
     *
     * <p>{@code POST /v1/pages/form}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1PagesForm(Object body, String idempotencyKey) {
        return call("POST", "/v1/pages/form", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The people who signed up on this Space's Pages.
     *
     * <p>{@code GET /v1/spaces/{key}/end-users}, scope {@code members:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyEndusers(String key) {
        return call("GET", "/v1/spaces/{key}/end-users", new String[] {key}, null, null);
    }

    /**
     * Remove one of the Space's end users.
     *
     * <p>{@code DELETE /v1/spaces/{key}/end-users/{user}}, scope {@code members:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyEndusersUser(String key, String user, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/end-users/{user}", new String[] {key, user}, query, null);
    }

    /**
     * Make a code to print on a Thing.
     *
     * <p>{@code POST /v1/spaces/{key}/things/{thing}/claim-codes}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyThingsThingClaimcodes(String key, String thing, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/things/{thing}/claim-codes", new String[] {key, thing}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The codes printed for Things, and who claimed each.
     *
     * <p>{@code GET /v1/spaces/{key}/claim-codes}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyClaimcodes(String key) {
        return call("GET", "/v1/spaces/{key}/claim-codes", new String[] {key}, null, null);
    }

    /**
     * Take a claimed Thing back.
     *
     * <p>{@code POST /v1/spaces/{key}/claim-codes/{code}/release}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyClaimcodesCodeRelease(String key, String code, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/claim-codes/{code}/release", new String[] {key, code}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Delete a code.
     *
     * <p>{@code DELETE /v1/spaces/{key}/claim-codes/{code}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyClaimcodesCode(String key, String code, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/claim-codes/{code}", new String[] {key, code}, query, null);
    }

    /**
     * Record how long a first connection took.
     *
     * <p>{@code POST /v1/spaces/{key}/first-values}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyFirstvalues(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/first-values", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List calculated Signals.
     *
     * <p>{@code GET /v1/spaces/{key}/calculated}, scope {@code things:read}
     * @param query may be null; by name: {@code thing}, {@code kind}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyCalculated(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/calculated", new String[] {key}, query, null);
    }

    /**
     * Make a calculated Signal.
     *
     * <p>{@code POST /v1/spaces/{key}/calculated}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyCalculated(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/calculated", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Try a formula on the last 24 hours.
     *
     * <p>{@code POST /v1/spaces/{key}/calculated/try}, scope {@code things:read}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyCalculatedTry(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/calculated/try", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a calculated Signal.
     *
     * <p>{@code GET /v1/spaces/{key}/calculated/{calculated}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyCalculatedCalculated(String key, String calculated) {
        return call("GET", "/v1/spaces/{key}/calculated/{calculated}", new String[] {key, calculated}, null, null);
    }

    /**
     * Change a calculated Signal.
     *
     * <p>{@code PATCH /v1/spaces/{key}/calculated/{calculated}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyCalculatedCalculated(String key, String calculated, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/calculated/{calculated}", new String[] {key, calculated}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a calculated Signal.
     *
     * <p>{@code DELETE /v1/spaces/{key}/calculated/{calculated}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyCalculatedCalculated(String key, String calculated, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/calculated/{calculated}", new String[] {key, calculated}, query, null);
    }

    /**
     * Find a place by its address.
     *
     * <p>{@code GET /v1/spaces/{key}/places}, scope {@code space:read}
     * @param query may be null; by name: {@code q}, {@code near}, {@code limit}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyPlaces(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/places", new String[] {key}, query, null);
    }

    /**
     * The place under a point, in words.
     *
     * <p>{@code GET /v1/spaces/{key}/places/at}, scope {@code space:read}
     * @param query may be null; by name: {@code lat}, {@code lon}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyPlacesAt(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/places/at", new String[] {key}, query, null);
    }

    /**
     * List zones.
     *
     * <p>{@code GET /v1/spaces/{key}/zones}, scope {@code things:read}
     * @param query may be null; by name: {@code things}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyZones(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/zones", new String[] {key}, query, null);
    }

    /**
     * Make a zone.
     *
     * <p>{@code POST /v1/spaces/{key}/zones}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyZones(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/zones", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Read a zone.
     *
     * <p>{@code GET /v1/spaces/{key}/zones/{zone}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyZonesZone(String key, String zone) {
        return call("GET", "/v1/spaces/{key}/zones/{zone}", new String[] {key, zone}, null, null);
    }

    /**
     * Change a zone.
     *
     * <p>{@code PATCH /v1/spaces/{key}/zones/{zone}}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyZonesZone(String key, String zone, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/zones/{zone}", new String[] {key, zone}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a zone.
     *
     * <p>{@code DELETE /v1/spaces/{key}/zones/{zone}}, scope {@code boards:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyZonesZone(String key, String zone, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/zones/{zone}", new String[] {key, zone}, query, null);
    }

    /**
     * List the Things in a zone.
     *
     * <p>{@code GET /v1/spaces/{key}/zones/{zone}/things}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyZonesZoneThings(String key, String zone) {
        return call("GET", "/v1/spaces/{key}/zones/{zone}/things", new String[] {key, zone}, null, null);
    }

    /**
     * List who went in and out of a zone.
     *
     * <p>{@code GET /v1/spaces/{key}/zones/{zone}/events}, scope {@code things:read}
     * @param query may be null; by name: {@code limit}, {@code thing}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyZonesZoneEvents(String key, String zone, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/zones/{zone}/events", new String[] {key, zone}, query, null);
    }

    /**
     * What happened in a Space.
     *
     * <p>{@code GET /v1/spaces/{key}/activity}, scope {@code things:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code thing}, {@code kind}, {@code type}, {@code from}, {@code to}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyActivity(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/activity", new String[] {key}, query, null);
    }

    /**
     * List exports.
     *
     * <p>{@code GET /v1/spaces/{key}/exports}, scope {@code things:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyExports(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/exports", new String[] {key}, query, null);
    }

    /**
     * Export values as a file.
     *
     * <p>{@code POST /v1/spaces/{key}/exports}, scope {@code things:read}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyExports(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/exports", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Read an export.
     *
     * <p>{@code GET /v1/spaces/{key}/exports/{export}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyExportsExport(String key, String export) {
        return call("GET", "/v1/spaces/{key}/exports/{export}", new String[] {key, export}, null, null);
    }

    /**
     * Delete an export.
     *
     * <p>{@code DELETE /v1/spaces/{key}/exports/{export}}, scope {@code things:read}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyExportsExport(String key, String export, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/exports/{export}", new String[] {key, export}, query, null);
    }

    /**
     * Download an export's file.
     *
     * <p>{@code GET /v1/spaces/{key}/exports/{export}/file}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyExportsExportFile(String key, String export) {
        return call("GET", "/v1/spaces/{key}/exports/{export}/file", new String[] {key, export}, null, null);
    }

    /**
     * Who is on call.
     *
     * <p>{@code GET /v1/spaces/{key}/on-call}, scope {@code members:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyOncall(String key) {
        return call("GET", "/v1/spaces/{key}/on-call", new String[] {key}, null, null);
    }

    /**
     * Add a line to the on-call table.
     *
     * <p>{@code POST /v1/spaces/{key}/on-call/shifts}, scope {@code members:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyOncallShifts(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/on-call/shifts", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Remove a line of the on-call table.
     *
     * <p>{@code DELETE /v1/spaces/{key}/on-call/shifts/{shift}}, scope {@code members:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyOncallShiftsShift(String key, String shift, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/on-call/shifts/{shift}", new String[] {key, shift}, query, null);
    }

    /**
     * Put someone on call for a stretch.
     *
     * <p>{@code POST /v1/spaces/{key}/on-call/swaps}, scope {@code members:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyOncallSwaps(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/on-call/swaps", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Remove a swap.
     *
     * <p>{@code DELETE /v1/spaces/{key}/on-call/swaps/{swap}}, scope {@code members:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyOncallSwapsSwap(String key, String swap, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/on-call/swaps/{swap}", new String[] {key, swap}, query, null);
    }

    /**
     * How you are told of alerts here.
     *
     * <p>{@code GET /v1/spaces/{key}/telling}, scope {@code alerts:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyTelling(String key) {
        return call("GET", "/v1/spaces/{key}/telling", new String[] {key}, null, null);
    }

    /**
     * Change your quiet hours, or whether alerts are emailed to you.
     *
     * <p>{@code PATCH /v1/spaces/{key}/telling}, scope {@code alerts:read}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyTelling(String key, Object body) {
        return call("PATCH", "/v1/spaces/{key}/telling", new String[] {key}, null, body);
    }

    /**
     * Turn alerts on for this device.
     *
     * <p>{@code POST /v1/spaces/{key}/telling/devices}, scope {@code alerts:read}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyTellingDevices(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/telling/devices", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Turn alerts off for a device of yours.
     *
     * <p>{@code DELETE /v1/spaces/{key}/telling/devices/{device}}, scope {@code alerts:read}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyTellingDevicesDevice(String key, String device, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/telling/devices/{device}", new String[] {key, device}, query, null);
    }

    /**
     * Who was told of an alert.
     *
     * <p>{@code GET /v1/spaces/{key}/alerts/{alert}/told}, scope {@code alerts:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyAlertsAlertTold(String key, String alert) {
        return call("GET", "/v1/spaces/{key}/alerts/{alert}/told", new String[] {key, alert}, null, null);
    }

    /**
     * List scheduled reports.
     *
     * <p>{@code GET /v1/spaces/{key}/reports}, scope {@code boards:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyReports(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/reports", new String[] {key}, query, null);
    }

    /**
     * Make a scheduled report.
     *
     * <p>{@code POST /v1/spaces/{key}/reports}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyReports(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/reports", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Read a scheduled report.
     *
     * <p>{@code GET /v1/spaces/{key}/reports/{report}}, scope {@code boards:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyReportsReport(String key, String report) {
        return call("GET", "/v1/spaces/{key}/reports/{report}", new String[] {key, report}, null, null);
    }

    /**
     * Change a scheduled report, or turn it off and on.
     *
     * <p>{@code PATCH /v1/spaces/{key}/reports/{report}}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyReportsReport(String key, String report, Object body) {
        return call("PATCH", "/v1/spaces/{key}/reports/{report}", new String[] {key, report}, null, body);
    }

    /**
     * Delete a scheduled report.
     *
     * <p>{@code DELETE /v1/spaces/{key}/reports/{report}}, scope {@code boards:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyReportsReport(String key, String report, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/reports/{report}", new String[] {key, report}, query, null);
    }

    /**
     * Send a report now.
     *
     * <p>{@code POST /v1/spaces/{key}/reports/{report}/run}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyReportsReportRun(String key, String report, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/reports/{report}/run", new String[] {key, report}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List a report's runs.
     *
     * <p>{@code GET /v1/spaces/{key}/reports/{report}/runs}, scope {@code boards:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyReportsReportRuns(String key, String report, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/reports/{report}/runs", new String[] {key, report}, query, null);
    }

    /**
     * Download a run's PDF or CSV.
     *
     * <p>{@code GET /v1/spaces/{key}/reports/{report}/runs/{run}/file}, scope {@code boards:read}
     * @param query may be null; by name: {@code kind}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyReportsReportRunsRunFile(String key, String report, String run, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/reports/{report}/runs/{run}/file", new String[] {key, report, run}, query, null);
    }

    /**
     * List LoRaWAN integrations.
     *
     * <p>{@code GET /v1/spaces/{key}/integrations}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyIntegrations(String key) {
        return call("GET", "/v1/spaces/{key}/integrations", new String[] {key}, null, null);
    }

    /**
     * Connect a network or a cloud.
     *
     * <p>{@code POST /v1/spaces/{key}/integrations}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyIntegrations(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/integrations", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Read a LoRaWAN integration.
     *
     * <p>{@code GET /v1/spaces/{key}/integrations/{integration}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyIntegrationsIntegration(String key, String integration) {
        return call("GET", "/v1/spaces/{key}/integrations/{integration}", new String[] {key, integration}, null, null);
    }

    /**
     * Change a LoRaWAN integration.
     *
     * <p>{@code PATCH /v1/spaces/{key}/integrations/{integration}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyIntegrationsIntegration(String key, String integration, Object body) {
        return call("PATCH", "/v1/spaces/{key}/integrations/{integration}", new String[] {key, integration}, null, body);
    }

    /**
     * Delete a LoRaWAN integration.
     *
     * <p>{@code DELETE /v1/spaces/{key}/integrations/{integration}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyIntegrationsIntegration(String key, String integration, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/integrations/{integration}", new String[] {key, integration}, query, null);
    }

    /**
     * List the devices of an integration.
     *
     * <p>{@code GET /v1/spaces/{key}/integrations/{integration}/devices}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyIntegrationsIntegrationDevices(String key, String integration) {
        return call("GET", "/v1/spaces/{key}/integrations/{integration}/devices", new String[] {key, integration}, null, null);
    }

    /**
     * Make a new secret for a LoRaWAN integration.
     *
     * <p>{@code POST /v1/spaces/{key}/integrations/{integration}/secret}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyIntegrationsIntegrationSecret(String key, String integration, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/integrations/{integration}/secret", new String[] {key, integration}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * An uplink from a network server.
     *
     * <p>{@code POST /v1/spaces/{key}/integrations/{integration}/uplink}, scope {@code messages:write}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyIntegrationsIntegrationUplink(String key, String integration, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/integrations/{integration}/uplink", new String[] {key, integration}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List secrets.
     *
     * <p>{@code GET /v1/spaces/{key}/secrets}, scope {@code secrets:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeySecrets(String key) {
        return call("GET", "/v1/spaces/{key}/secrets", new String[] {key}, null, null);
    }

    /**
     * Keep a secret.
     *
     * <p>{@code POST /v1/spaces/{key}/secrets}, scope {@code secrets:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeySecrets(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/secrets", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Read a secret's name and hint.
     *
     * <p>{@code GET /v1/spaces/{key}/secrets/{secret}}, scope {@code secrets:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeySecretsSecret(String key, String secret) {
        return call("GET", "/v1/spaces/{key}/secrets/{secret}", new String[] {key, secret}, null, null);
    }

    /**
     * Replace a secret's value.
     *
     * <p>{@code PATCH /v1/spaces/{key}/secrets/{secret}}, scope {@code secrets:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeySecretsSecret(String key, String secret, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/secrets/{secret}", new String[] {key, secret}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a secret.
     *
     * <p>{@code DELETE /v1/spaces/{key}/secrets/{secret}}, scope {@code secrets:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeySecretsSecret(String key, String secret, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/secrets/{secret}", new String[] {key, secret}, query, null);
    }

    /**
     * When a secret was used.
     *
     * <p>{@code GET /v1/spaces/{key}/secrets/{secret}/uses}, scope {@code secrets:read}
     * @param query may be null; by name: {@code limit}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeySecretsSecretUses(String key, String secret, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/secrets/{secret}/uses", new String[] {key, secret}, query, null);
    }

    /**
     * List Rules.
     *
     * <p>{@code GET /v1/spaces/{key}/rules}, scope {@code rules:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyRules(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/rules", new String[] {key}, query, null);
    }

    /**
     * Create a Rule.
     *
     * <p>{@code POST /v1/spaces/{key}/rules}, scope {@code rules:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyRules(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/rules", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Start finding your Telegram chat.
     *
     * <p>{@code POST /v1/spaces/{key}/telegram/code}, scope {@code rules:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyTelegramCode(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/telegram/code", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Find the Telegram chat you just wrote from.
     *
     * <p>{@code POST /v1/spaces/{key}/telegram/find}, scope {@code rules:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyTelegramFind(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/telegram/find", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Try a Rule on what was sent lately.
     *
     * <p>{@code POST /v1/spaces/{key}/rules/try}, scope {@code rules:read}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyRulesTry(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/rules/try", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a Rule.
     *
     * <p>{@code GET /v1/spaces/{key}/rules/{rule}}, scope {@code rules:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyRulesRule(String key, String rule) {
        return call("GET", "/v1/spaces/{key}/rules/{rule}", new String[] {key, rule}, null, null);
    }

    /**
     * Change a Rule.
     *
     * <p>{@code PATCH /v1/spaces/{key}/rules/{rule}}, scope {@code rules:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyRulesRule(String key, String rule, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/rules/{rule}", new String[] {key, rule}, null, body, "If-Match", ifMatch);
    }

    /**
     * Delete a Rule.
     *
     * <p>{@code DELETE /v1/spaces/{key}/rules/{rule}}, scope {@code rules:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyRulesRule(String key, String rule, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/rules/{rule}", new String[] {key, rule}, query, null, "If-Match", ifMatch);
    }

    /**
     * What a Rule did lately.
     *
     * <p>{@code GET /v1/spaces/{key}/rules/{rule}/history}, scope {@code rules:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyRulesRuleHistory(String key, String rule, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/rules/{rule}/history", new String[] {key, rule}, query, null);
    }

    /**
     * Run a Rule now.
     *
     * <p>{@code POST /v1/spaces/{key}/rules/{rule}/run}, scope {@code commands:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyRulesRuleRun(String key, String rule, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/rules/{rule}/run", new String[] {key, rule}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List scenes.
     *
     * <p>{@code GET /v1/spaces/{key}/scenes}, scope {@code rules:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyScenes(String key) {
        return call("GET", "/v1/spaces/{key}/scenes", new String[] {key}, null, null);
    }

    /**
     * Make a scene.
     *
     * <p>{@code POST /v1/spaces/{key}/scenes}, scope {@code rules:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyScenes(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/scenes", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Run a scene.
     *
     * <p>{@code POST /v1/spaces/{key}/scenes/{scene}/run}, scope {@code commands:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyScenesSceneRun(String key, String scene, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/scenes/{scene}/run", new String[] {key, scene}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * What a Rule's webhooks are signed with.
     *
     * <p>{@code GET /v1/spaces/{key}/rules/{rule}/secret}, scope {@code rules:write}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyRulesRuleSecret(String key, String rule) {
        return call("GET", "/v1/spaces/{key}/rules/{rule}/secret", new String[] {key, rule}, null, null);
    }

    /**
     * The history of a Rule.
     *
     * <p>{@code GET /v1/spaces/{key}/rules/{rule}/versions}, scope {@code rules:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyRulesRuleVersions(String key, String rule, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/rules/{rule}/versions", new String[] {key, rule}, query, null);
    }

    /**
     * Go back to a version of a Rule.
     *
     * <p>{@code POST /v1/spaces/{key}/rules/{rule}/versions/{number}/restore}, scope {@code rules:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyRulesRuleVersionsNumberRestore(String key, String rule, String number, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/rules/{rule}/versions/{number}/restore", new String[] {key, rule, number}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Deleted lately.
     *
     * <p>{@code GET /v1/spaces/{key}/deleted}, scope {@code space:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyDeleted(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/deleted", new String[] {key}, query, null);
    }

    /**
     * Bring back something that was deleted.
     *
     * <p>{@code POST /v1/spaces/{key}/deleted/{id}/restore}, scope {@code space:read}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyDeletedIdRestore(String key, String id, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/deleted/{id}/restore", new String[] {key, id}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Remove for good now.
     *
     * <p>{@code DELETE /v1/spaces/{key}/deleted/{id}}, scope {@code space:read}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyDeletedId(String key, String id, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/deleted/{id}", new String[] {key, id}, query, null);
    }

    /**
     * List alerts.
     *
     * <p>{@code GET /v1/spaces/{key}/alerts}, scope {@code alerts:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code show}, {@code run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyAlerts(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/alerts", new String[] {key}, query, null);
    }

    /**
     * Get an alert.
     *
     * <p>{@code GET /v1/spaces/{key}/alerts/{alert}}, scope {@code alerts:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyAlertsAlert(String key, String alert) {
        return call("GET", "/v1/spaces/{key}/alerts/{alert}", new String[] {key, alert}, null, null);
    }

    /**
     * Take an alert.
     *
     * <p>{@code POST /v1/spaces/{key}/alerts/{alert}/take}, scope {@code alerts:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyAlertsAlertTake(String key, String alert, Object body, String idempotencyKey, String ifMatch) {
        return call("POST", "/v1/spaces/{key}/alerts/{alert}/take", new String[] {key, alert}, null, body, "Idempotency-Key", idempotencyKey, "If-Match", ifMatch);
    }

    /**
     * Snooze an alert.
     *
     * <p>{@code POST /v1/spaces/{key}/alerts/{alert}/snooze}, scope {@code alerts:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyAlertsAlertSnooze(String key, String alert, Object body, String idempotencyKey, String ifMatch) {
        return call("POST", "/v1/spaces/{key}/alerts/{alert}/snooze", new String[] {key, alert}, null, body, "Idempotency-Key", idempotencyKey, "If-Match", ifMatch);
    }

    /**
     * Give an alert to a member.
     *
     * <p>{@code POST /v1/spaces/{key}/alerts/{alert}/assign}, scope {@code alerts:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyAlertsAlertAssign(String key, String alert, Object body, String idempotencyKey, String ifMatch) {
        return call("POST", "/v1/spaces/{key}/alerts/{alert}/assign", new String[] {key, alert}, null, body, "Idempotency-Key", idempotencyKey, "If-Match", ifMatch);
    }

    /**
     * Finish an alert.
     *
     * <p>{@code POST /v1/spaces/{key}/alerts/{alert}/done}, scope {@code alerts:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyAlertsAlertDone(String key, String alert, Object body, String idempotencyKey, String ifMatch) {
        return call("POST", "/v1/spaces/{key}/alerts/{alert}/done", new String[] {key, alert}, null, body, "Idempotency-Key", idempotencyKey, "If-Match", ifMatch);
    }

    /**
     * Open an alert again.
     *
     * <p>{@code POST /v1/spaces/{key}/alerts/{alert}/reopen}, scope {@code alerts:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyAlertsAlertReopen(String key, String alert, Object body, String idempotencyKey, String ifMatch) {
        return call("POST", "/v1/spaces/{key}/alerts/{alert}/reopen", new String[] {key, alert}, null, body, "Idempotency-Key", idempotencyKey, "If-Match", ifMatch);
    }

    /**
     * List the Space's own roles.
     *
     * <p>{@code GET /v1/spaces/{key}/roles}, scope {@code members:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyRoles(String key) {
        return call("GET", "/v1/spaces/{key}/roles", new String[] {key}, null, null);
    }

    /**
     * Make a role of the Space's own.
     *
     * <p>{@code POST /v1/spaces/{key}/roles}, scope {@code members:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyRoles(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/roles", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a role.
     *
     * <p>{@code GET /v1/spaces/{key}/roles/{role}}, scope {@code members:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyRolesRole(String key, String role) {
        return call("GET", "/v1/spaces/{key}/roles/{role}", new String[] {key, role}, null, null);
    }

    /**
     * Change a role.
     *
     * <p>{@code PATCH /v1/spaces/{key}/roles/{role}}, scope {@code members:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyRolesRole(String key, String role, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/roles/{role}", new String[] {key, role}, null, body, "If-Match", ifMatch);
    }

    /**
     * Remove a role.
     *
     * <p>{@code DELETE /v1/spaces/{key}/roles/{role}}, scope {@code members:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyRolesRole(String key, String role, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/roles/{role}", new String[] {key, role}, query, null);
    }

    /**
     * Bring in many Things from a file.
     *
     * <p>{@code POST /v1/spaces/{key}/things/imports}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyThingsImports(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/things/imports", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The files of Things brought in lately.
     *
     * <p>{@code GET /v1/spaces/{key}/thing-imports}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThingimports(String key) {
        return call("GET", "/v1/spaces/{key}/thing-imports", new String[] {key}, null, null);
    }

    /**
     * How far an import is.
     *
     * <p>{@code GET /v1/spaces/{key}/thing-imports/{import}}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThingimportsImport(String key, String import_) {
        return call("GET", "/v1/spaces/{key}/thing-imports/{import}", new String[] {key, import_}, null, null);
    }

    /**
     * Take the file of the new Things' tokens, once.
     *
     * <p>{@code POST /v1/spaces/{key}/thing-imports/{import}/tokens}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyThingimportsImportTokens(String key, String import_, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/thing-imports/{import}/tokens", new String[] {key, import_}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * This one broke: here is the new one.
     *
     * <p>{@code POST /v1/spaces/{key}/things/{thing}/replace}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyThingsThingReplace(String key, String thing, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/things/{thing}/replace", new String[] {key, thing}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * How a Thing is.
     *
     * <p>{@code GET /v1/spaces/{key}/things/{thing}/health}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyThingsThingHealth(String key, String thing) {
        return call("GET", "/v1/spaces/{key}/things/{thing}/health", new String[] {key, thing}, null, null);
    }

    /**
     * The Space's firmware key, its public half.
     *
     * <p>{@code GET /v1/spaces/{key}/firmware-key}, scope {@code firmware:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFirmwarekey(String key) {
        return call("GET", "/v1/spaces/{key}/firmware-key", new String[] {key}, null, null);
    }

    /**
     * List the Space's firmware.
     *
     * <p>{@code GET /v1/spaces/{key}/firmware}, scope {@code firmware:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFirmware(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/firmware", new String[] {key}, query, null);
    }

    /**
     * Keep a firmware.
     *
     * <p>{@code POST /v1/spaces/{key}/firmware}, scope {@code firmware:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyFirmware(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/firmware", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a firmware's name, version and size.
     *
     * <p>{@code GET /v1/spaces/{key}/firmware/{firmware}}, scope {@code firmware:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFirmwareFirmware(String key, String firmware) {
        return call("GET", "/v1/spaces/{key}/firmware/{firmware}", new String[] {key, firmware}, null, null);
    }

    /**
     * Delete a firmware.
     *
     * <p>{@code DELETE /v1/spaces/{key}/firmware/{firmware}}, scope {@code firmware:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyFirmwareFirmware(String key, String firmware, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/firmware/{firmware}", new String[] {key, firmware}, query, null);
    }

    /**
     * Get a firmware's bytes.
     *
     * <p>{@code GET /v1/spaces/{key}/firmware/{firmware}/content}, scope {@code firmware:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFirmwareFirmwareContent(String key, String firmware) {
        return call("GET", "/v1/spaces/{key}/firmware/{firmware}/content", new String[] {key, firmware}, null, null);
    }

    /**
     * List the Space's firmware campaigns.
     *
     * <p>{@code GET /v1/spaces/{key}/firmware-campaigns}, scope {@code firmware:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFirmwarecampaigns(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/firmware-campaigns", new String[] {key}, query, null);
    }

    /**
     * Send a firmware to many Things, in stages.
     *
     * <p>{@code POST /v1/spaces/{key}/firmware-campaigns}, scope {@code firmware:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyFirmwarecampaigns(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/firmware-campaigns", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * How a firmware campaign goes.
     *
     * <p>{@code GET /v1/spaces/{key}/firmware-campaigns/{campaign}}, scope {@code firmware:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFirmwarecampaignsCampaign(String key, String campaign) {
        return call("GET", "/v1/spaces/{key}/firmware-campaigns/{campaign}", new String[] {key, campaign}, null, null);
    }

    /**
     * The Things of a firmware campaign, and how far each is.
     *
     * <p>{@code GET /v1/spaces/{key}/firmware-campaigns/{campaign}/things}, scope {@code firmware:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code state}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyFirmwarecampaignsCampaignThings(String key, String campaign, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/firmware-campaigns/{campaign}/things", new String[] {key, campaign}, query, null);
    }

    /**
     * Stop a firmware campaign.
     *
     * <p>{@code POST /v1/spaces/{key}/firmware-campaigns/{campaign}/stop}, scope {@code firmware:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyFirmwarecampaignsCampaignStop(String key, String campaign, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/firmware-campaigns/{campaign}/stop", new String[] {key, campaign}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Put the old firmware back.
     *
     * <p>{@code POST /v1/spaces/{key}/firmware-campaigns/{campaign}/back}, scope {@code firmware:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyFirmwarecampaignsCampaignBack(String key, String campaign, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/firmware-campaigns/{campaign}/back", new String[] {key, campaign}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List the Space's customers.
     *
     * <p>{@code GET /v1/spaces/{key}/customers}, scope {@code customers:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyCustomers(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/customers", new String[] {key}, query, null);
    }

    /**
     * Add a customer.
     *
     * <p>{@code POST /v1/spaces/{key}/customers}, scope {@code customers:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyCustomers(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/customers", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a customer.
     *
     * <p>{@code GET /v1/spaces/{key}/customers/{customer}}, scope {@code customers:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyCustomersCustomer(String key, String customer) {
        return call("GET", "/v1/spaces/{key}/customers/{customer}", new String[] {key, customer}, null, null);
    }

    /**
     * Change a customer.
     *
     * <p>{@code PATCH /v1/spaces/{key}/customers/{customer}}, scope {@code customers:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyCustomersCustomer(String key, String customer, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/customers/{customer}", new String[] {key, customer}, null, body, "If-Match", ifMatch);
    }

    /**
     * Remove a customer.
     *
     * <p>{@code DELETE /v1/spaces/{key}/customers/{customer}}, scope {@code customers:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyCustomersCustomer(String key, String customer, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/customers/{customer}", new String[] {key, customer}, query, null);
    }

    /**
     * What a customer used in a month.
     *
     * <p>{@code GET /v1/spaces/{key}/customers/{customer}/usage}, scope {@code customers:read}
     * @param query may be null; by name: {@code month}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyCustomersCustomerUsage(String key, String customer, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/customers/{customer}/usage", new String[] {key, customer}, query, null);
    }

    /**
     * Say a Thing is a customer's.
     *
     * <p>{@code PUT /v1/spaces/{key}/customers/{customer}/things/{thing}}, scope {@code customers:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1SpacesKeyCustomersCustomerThingsThing(String key, String customer, String thing, Object body) {
        return call("PUT", "/v1/spaces/{key}/customers/{customer}/things/{thing}", new String[] {key, customer, thing}, null, body);
    }

    /**
     * A Thing is no longer a customer's.
     *
     * <p>{@code DELETE /v1/spaces/{key}/customers/{customer}/things/{thing}}, scope {@code customers:write}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyCustomersCustomerThingsThing(String key, String customer, String thing) {
        return call("DELETE", "/v1/spaces/{key}/customers/{customer}/things/{thing}", new String[] {key, customer, thing}, null, null);
    }

    /**
     * Say someone who signs in on the Space's Pages is one of a customer's people.
     *
     * <p>{@code PUT /v1/spaces/{key}/customers/{customer}/people/{person}}, scope {@code customers:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1SpacesKeyCustomersCustomerPeoplePerson(String key, String customer, String person, Object body) {
        return call("PUT", "/v1/spaces/{key}/customers/{customer}/people/{person}", new String[] {key, customer, person}, null, body);
    }

    /**
     * Someone is no longer one of a customer's people.
     *
     * <p>{@code DELETE /v1/spaces/{key}/customers/{customer}/people/{person}}, scope {@code customers:write}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyCustomersCustomerPeoplePerson(String key, String customer, String person) {
        return call("DELETE", "/v1/spaces/{key}/customers/{customer}/people/{person}", new String[] {key, customer, person}, null, null);
    }

    /**
     * Say a Page is for a customer's people alone.
     *
     * <p>{@code PUT /v1/spaces/{key}/customers/{customer}/pages/{page}}, scope {@code customers:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1SpacesKeyCustomersCustomerPagesPage(String key, String customer, String page, Object body) {
        return call("PUT", "/v1/spaces/{key}/customers/{customer}/pages/{page}", new String[] {key, customer, page}, null, body);
    }

    /**
     * A Page is no longer for a customer's people alone.
     *
     * <p>{@code DELETE /v1/spaces/{key}/customers/{customer}/pages/{page}}, scope {@code customers:write}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyCustomersCustomerPagesPage(String key, String customer, String page) {
        return call("DELETE", "/v1/spaces/{key}/customers/{customer}/pages/{page}", new String[] {key, customer, page}, null, null);
    }

    /**
     * How the Space's customers are charged.
     *
     * <p>{@code GET /v1/spaces/{key}/charging}, scope {@code customers:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyCharging(String key) {
        return call("GET", "/v1/spaces/{key}/charging", new String[] {key}, null, null);
    }

    /**
     * Set the prices customers are charged.
     *
     * <p>{@code PUT /v1/spaces/{key}/charging}, scope {@code customers:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1SpacesKeyCharging(String key, Object body) {
        return call("PUT", "/v1/spaces/{key}/charging", new String[] {key}, null, body);
    }

    /**
     * Connect the owner's own payment account.
     *
     * <p>{@code POST /v1/spaces/{key}/charging/connect}, scope {@code customers:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyChargingConnect(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/charging/connect", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Ask the payment account whether it can charge yet.
     *
     * <p>{@code POST /v1/spaces/{key}/charging/check}, scope {@code customers:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyChargingCheck(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/charging/check", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Let go of the payment account.
     *
     * <p>{@code DELETE /v1/spaces/{key}/charging/account}, scope {@code customers:write}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyChargingAccount(String key) {
        return call("DELETE", "/v1/spaces/{key}/charging/account", new String[] {key}, null, null);
    }

    /**
     * The invoices made for the Space's customers.
     *
     * <p>{@code GET /v1/spaces/{key}/charging/invoices}, scope {@code customers:read}
     * @param query may be null; by name: {@code customer}, {@code limit}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyChargingInvoices(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/charging/invoices", new String[] {key}, query, null);
    }

    /**
     * List members.
     *
     * <p>{@code GET /v1/spaces/{key}/members}, scope {@code members:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyMembers(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/members", new String[] {key}, query, null);
    }

    /**
     * Add a member.
     *
     * <p>{@code POST /v1/spaces/{key}/members}, scope {@code members:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyMembers(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/members", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Get a member.
     *
     * <p>{@code GET /v1/spaces/{key}/members/{user}}, scope {@code members:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyMembersUser(String key, String user) {
        return call("GET", "/v1/spaces/{key}/members/{user}", new String[] {key, user}, null, null);
    }

    /**
     * Change a member's role.
     *
     * <p>{@code PATCH /v1/spaces/{key}/members/{user}}, scope {@code members:write}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyMembersUser(String key, String user, Object body, String ifMatch) {
        return call("PATCH", "/v1/spaces/{key}/members/{user}", new String[] {key, user}, null, body, "If-Match", ifMatch);
    }

    /**
     * Remove a member.
     *
     * <p>{@code DELETE /v1/spaces/{key}/members/{user}}, scope {@code members:write}
     * @param query may be null; by name: {@code dry_run}
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyMembersUser(String key, String user, Map<String, ?> query, String ifMatch) {
        return call("DELETE", "/v1/spaces/{key}/members/{user}", new String[] {key, user}, query, null, "If-Match", ifMatch);
    }

    /**
     * Invitations still waiting for someone.
     *
     * <p>{@code GET /v1/spaces/{key}/invites}, scope {@code members:write}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyInvites(String key) {
        return call("GET", "/v1/spaces/{key}/invites", new String[] {key}, null, null);
    }

    /**
     * Invite someone with a link.
     *
     * <p>{@code POST /v1/spaces/{key}/invites}, scope {@code members:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyInvites(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/invites", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Take an invitation back.
     *
     * <p>{@code DELETE /v1/spaces/{key}/invites/{id}}, scope {@code members:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyInvitesId(String key, String id, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/invites/{id}", new String[] {key, id}, query, null);
    }

    /**
     * Join a Space with an invitation.
     *
     * <p>{@code POST /v1/invites/accept}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1InvitesAccept(Object body, String idempotencyKey) {
        return call("POST", "/v1/invites/accept", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List API keys.
     *
     * <p>{@code GET /v1/spaces/{key}/keys}, scope {@code keys:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyKeys(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/keys", new String[] {key}, query, null);
    }

    /**
     * Create an API key.
     *
     * <p>{@code POST /v1/spaces/{key}/keys}, scope {@code keys:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyKeys(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/keys", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Change where an API key works from.
     *
     * <p>{@code PATCH /v1/spaces/{key}/keys/{id}}, scope {@code keys:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyKeysId(String key, String id, Object body) {
        return call("PATCH", "/v1/spaces/{key}/keys/{id}", new String[] {key, id}, null, body);
    }

    /**
     * Revoke an API key.
     *
     * <p>{@code DELETE /v1/spaces/{key}/keys/{id}}, scope {@code keys:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyKeysId(String key, String id, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/keys/{id}", new String[] {key, id}, query, null);
    }

    /**
     * The template gallery.
     *
     * <p>{@code GET /v1/templates}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1Templates() {
        return call("GET", "/v1/templates", new String[] {}, null, null);
    }

    /**
     * One template.
     *
     * <p>{@code GET /v1/templates/{template}}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1TemplatesTemplate(String template) {
        return call("GET", "/v1/templates/{template}", new String[] {template}, null, null);
    }

    /**
     * Use a template.
     *
     * <p>{@code POST /v1/spaces/{key}/templates/{template}/use}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyTemplatesTemplateUse(String key, String template, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/templates/{template}/use", new String[] {key, template}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The pretend Things that still send.
     *
     * <p>{@code GET /v1/spaces/{key}/pretend}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyPretend(String key) {
        return call("GET", "/v1/spaces/{key}/pretend", new String[] {key}, null, null);
    }

    /**
     * Stop the pretend Things.
     *
     * <p>{@code DELETE /v1/spaces/{key}/pretend}, scope {@code things:write}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyPretend(String key) {
        return call("DELETE", "/v1/spaces/{key}/pretend", new String[] {key}, null, null);
    }

    /**
     * The templates this Space offered.
     *
     * <p>{@code GET /v1/spaces/{key}/templates}, scope {@code boards:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyTemplates(String key) {
        return call("GET", "/v1/spaces/{key}/templates", new String[] {key}, null, null);
    }

    /**
     * Offer this Space as a template.
     *
     * <p>{@code POST /v1/spaces/{key}/templates}, scope {@code boards:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyTemplates(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/templates", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Take an offered template back.
     *
     * <p>{@code DELETE /v1/spaces/{key}/templates/{offer}}, scope {@code boards:write}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyTemplatesOffer(String key, String offer) {
        return call("DELETE", "/v1/spaces/{key}/templates/{offer}", new String[] {key, offer}, null, null);
    }

    /**
     * The templates people offered.
     *
     * <p>{@code GET /v1/staff/templates}
     * @param query may be null; by name: {@code state}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1StaffTemplates(Map<String, ?> query) {
        return call("GET", "/v1/staff/templates", new String[] {}, query, null);
    }

    /**
     * List an offered template, or say why not.
     *
     * <p>{@code POST /v1/staff/templates/{offer}/review}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffTemplatesOfferReview(String offer, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/templates/{offer}/review", new String[] {offer}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * A Space as files.
     *
     * <p>{@code GET /v1/spaces/{key}/space-files}, scope {@code sync:read}
     * @param query may be null; by name: {@code as}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeySpacefiles(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/space-files", new String[] {key}, query, null);
    }

    /**
     * Bring files into a Space.
     *
     * <p>{@code POST /v1/spaces/{key}/space-files}, scope {@code sync:write}
     * @param body a Map or List, sent as JSON
     * @param query may be null; by name: {@code dry_run}
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeySpacefiles(String key, Object body, Map<String, ?> query, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/space-files", new String[] {key}, query, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The repository a Space follows.
     *
     * <p>{@code GET /v1/spaces/{key}/git-sync}, scope {@code sync:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyGitsync(String key) {
        return call("GET", "/v1/spaces/{key}/git-sync", new String[] {key}, null, null);
    }

    /**
     * Connect a Space to a repository.
     *
     * <p>{@code PUT /v1/spaces/{key}/git-sync}, scope {@code sync:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1SpacesKeyGitsync(String key, Object body) {
        return call("PUT", "/v1/spaces/{key}/git-sync", new String[] {key}, null, body);
    }

    /**
     * Stop following a repository.
     *
     * <p>{@code DELETE /v1/spaces/{key}/git-sync}, scope {@code sync:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyGitsync(String key, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/git-sync", new String[] {key}, query, null);
    }

    /**
     * What became of each look at the repository.
     *
     * <p>{@code GET /v1/spaces/{key}/git-sync/runs}, scope {@code sync:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyGitsyncRuns(String key) {
        return call("GET", "/v1/spaces/{key}/git-sync/runs", new String[] {key}, null, null);
    }

    /**
     * Look at the repository now.
     *
     * <p>{@code POST /v1/spaces/{key}/git-sync/now}, scope {@code sync:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyGitsyncNow(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/git-sync/now", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * New words for the repository's webhook.
     *
     * <p>{@code POST /v1/spaces/{key}/git-sync/hook-secret}, scope {@code sync:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyGitsyncHooksecret(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/git-sync/hook-secret", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * A repository's hook: something was pushed.
     *
     * <p>{@code POST /v1/git-sync/hook/{key}}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1GitsyncHookKey(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/git-sync/hook/{key}", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * OpenTelemetry metrics (OTLP over HTTP).
     *
     * <p>{@code POST /v1/spaces/{key}/otlp/v1/metrics}, scope {@code messages:write}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyOtlpV1Metrics(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/otlp/v1/metrics", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * OpenTelemetry traces are not taken.
     *
     * <p>{@code POST /v1/spaces/{key}/otlp/v1/traces}, scope {@code messages:write}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyOtlpV1Traces(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/otlp/v1/traces", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * OpenTelemetry logs are not taken.
     *
     * <p>{@code POST /v1/spaces/{key}/otlp/v1/logs}, scope {@code messages:write}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyOtlpV1Logs(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/otlp/v1/logs", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Prometheus remote write.
     *
     * <p>{@code POST /v1/spaces/{key}/prometheus/write}, scope {@code messages:write}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyPrometheusWrite(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/prometheus/write", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List the hooks out.
     *
     * <p>{@code GET /v1/spaces/{key}/hooks/out}, scope {@code rules:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyHooksOut(String key) {
        return call("GET", "/v1/spaces/{key}/hooks/out", new String[] {key}, null, null);
    }

    /**
     * Subscribe an address to what happens.
     *
     * <p>{@code POST /v1/spaces/{key}/hooks/out}, scope {@code rules:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyHooksOut(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/hooks/out", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Remove a hook out.
     *
     * <p>{@code DELETE /v1/spaces/{key}/hooks/out/{id}}, scope {@code rules:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyHooksOutId(String key, String id, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/hooks/out/{id}", new String[] {key, id}, query, null);
    }

    /**
     * List the scheduled exports.
     *
     * <p>{@code GET /v1/spaces/{key}/export-schedules}, scope {@code secrets:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyExportschedules(String key) {
        return call("GET", "/v1/spaces/{key}/export-schedules", new String[] {key}, null, null);
    }

    /**
     * Schedule an export.
     *
     * <p>{@code POST /v1/spaces/{key}/export-schedules}, scope {@code secrets:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyExportschedules(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/export-schedules", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Change a scheduled export.
     *
     * <p>{@code PUT /v1/spaces/{key}/export-schedules/{schedule}}, scope {@code secrets:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1SpacesKeyExportschedulesSchedule(String key, String schedule, Object body) {
        return call("PUT", "/v1/spaces/{key}/export-schedules/{schedule}", new String[] {key, schedule}, null, body);
    }

    /**
     * Remove a scheduled export.
     *
     * <p>{@code DELETE /v1/spaces/{key}/export-schedules/{schedule}}, scope {@code secrets:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyExportschedulesSchedule(String key, String schedule, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/export-schedules/{schedule}", new String[] {key, schedule}, query, null);
    }

    /**
     * List the Space's hooks.
     *
     * <p>{@code GET /v1/spaces/{key}/hooks}, scope {@code things:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyHooks(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/hooks", new String[] {key}, query, null);
    }

    /**
     * Make a hook.
     *
     * <p>{@code POST /v1/spaces/{key}/hooks}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyHooks(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/hooks", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * What a service posts to a hook.
     *
     * <p>{@code POST /v1/spaces/{key}/hooks/{hook}}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyHooksHook(String key, String hook, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/hooks/{hook}", new String[] {key, hook}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Change a hook.
     *
     * <p>{@code PATCH /v1/spaces/{key}/hooks/{hook}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyHooksHook(String key, String hook, Object body) {
        return call("PATCH", "/v1/spaces/{key}/hooks/{hook}", new String[] {key, hook}, null, body);
    }

    /**
     * Delete a hook.
     *
     * <p>{@code DELETE /v1/spaces/{key}/hooks/{hook}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyHooksHook(String key, String hook, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/hooks/{hook}", new String[] {key, hook}, query, null);
    }

    /**
     * A new address for a hook.
     *
     * <p>{@code POST /v1/spaces/{key}/hooks/{hook}/address}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyHooksHookAddress(String key, String hook, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/hooks/{hook}/address", new String[] {key, hook}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * List the Space's scheduled pulls.
     *
     * <p>{@code GET /v1/spaces/{key}/pulls}, scope {@code things:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyPulls(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/pulls", new String[] {key}, query, null);
    }

    /**
     * Make a scheduled pull.
     *
     * <p>{@code POST /v1/spaces/{key}/pulls}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyPulls(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/pulls", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Change a scheduled pull.
     *
     * <p>{@code PUT /v1/spaces/{key}/pulls/{pull}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1SpacesKeyPullsPull(String key, String pull, Object body) {
        return call("PUT", "/v1/spaces/{key}/pulls/{pull}", new String[] {key, pull}, null, body);
    }

    /**
     * Delete a scheduled pull.
     *
     * <p>{@code DELETE /v1/spaces/{key}/pulls/{pull}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyPullsPull(String key, String pull, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/pulls/{pull}", new String[] {key, pull}, query, null);
    }

    /**
     * Ask now.
     *
     * <p>{@code POST /v1/spaces/{key}/pulls/{pull}/now}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyPullsPullNow(String key, String pull, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/pulls/{pull}/now", new String[] {key, pull}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * What the SQL console can read.
     *
     * <p>{@code GET /v1/spaces/{key}/sql/views}, scope {@code sql:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeySqlViews(String key) {
        return call("GET", "/v1/spaces/{key}/sql/views", new String[] {key}, null, null);
    }

    /**
     * Run a read-only SQL query.
     *
     * <p>{@code POST /v1/spaces/{key}/sql}, scope {@code sql:read}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeySql(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/sql", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The queues this Space reads.
     *
     * <p>{@code GET /v1/spaces/{key}/queues}, scope {@code things:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyQueues(String key) {
        return call("GET", "/v1/spaces/{key}/queues", new String[] {key}, null, null);
    }

    /**
     * Read a queue.
     *
     * <p>{@code POST /v1/spaces/{key}/queues}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyQueues(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/queues", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Change a queue.
     *
     * <p>{@code PUT /v1/spaces/{key}/queues/{queue}}, scope {@code things:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1SpacesKeyQueuesQueue(String key, String queue, Object body) {
        return call("PUT", "/v1/spaces/{key}/queues/{queue}", new String[] {key, queue}, null, body);
    }

    /**
     * Stop reading a queue.
     *
     * <p>{@code DELETE /v1/spaces/{key}/queues/{queue}}, scope {@code things:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyQueuesQueue(String key, String queue, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/queues/{queue}", new String[] {key, queue}, query, null);
    }

    /**
     * Your plan, who is billed and how.
     *
     * <p>{@code GET /v1/account/billing}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountBilling() {
        return call("GET", "/v1/account/billing", new String[] {}, null, null);
    }

    /**
     * Change who is billed and how.
     *
     * <p>{@code PATCH /v1/account/billing}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1AccountBilling(Object body, String ifMatch) {
        return call("PATCH", "/v1/account/billing", new String[] {}, null, body, "If-Match", ifMatch);
    }

    /**
     * How this country may pay.
     *
     * <p>{@code GET /v1/account/billing/gateways}
     * @param query may be null; by name: {@code country}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountBillingGateways(Map<String, ?> query) {
        return call("GET", "/v1/account/billing/gateways", new String[] {}, query, null);
    }

    /**
     * Change the plan.
     *
     * <p>{@code POST /v1/account/billing/checkout}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountBillingCheckout(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/billing/checkout", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * The form that opens PayU's payment page.
     *
     * <p>{@code POST /v1/account/billing/payu/initiate}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountBillingPayuInitiate(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/billing/payu/initiate", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Where a payment on PayU's page stands.
     *
     * <p>{@code GET /v1/account/billing/payu/verify/{reference}}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountBillingPayuVerifyReference(String reference) {
        return call("GET", "/v1/account/billing/payu/verify/{reference}", new String[] {reference}, null, null);
    }

    /**
     * Back from PayU's payment page, with nothing said.
     *
     * <p>{@code GET /v1/billing/payu/return}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1BillingPayuReturn() {
        return call("GET", "/v1/billing/payu/return", new String[] {}, null, null);
    }

    /**
     * Back from PayU's payment page.
     *
     * <p>{@code POST /v1/billing/payu/return}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1BillingPayuReturn(Object body, String idempotencyKey) {
        return call("POST", "/v1/billing/payu/return", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Pay another way.
     *
     * <p>{@code POST /v1/account/billing/switch}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountBillingSwitch(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/billing/switch", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Pay an invoice now.
     *
     * <p>{@code POST /v1/account/invoices/{id}/pay}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountInvoicesIdPay(String id, Object body, String idempotencyKey) {
        return call("POST", "/v1/account/invoices/{id}/pay", new String[] {id}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Your invoices.
     *
     * <p>{@code GET /v1/account/invoices}
     * @param query may be null; by name: {@code limit}, {@code cursor}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountInvoices(Map<String, ?> query) {
        return call("GET", "/v1/account/invoices", new String[] {}, query, null);
    }

    /**
     * The money that moved.
     *
     * <p>{@code GET /v1/account/payments}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountPayments() {
        return call("GET", "/v1/account/payments", new String[] {}, null, null);
    }

    /**
     * One invoice.
     *
     * <p>{@code GET /v1/account/invoices/{id}}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountInvoicesId(String id) {
        return call("GET", "/v1/account/invoices/{id}", new String[] {id}, null, null);
    }

    /**
     * One invoice, as a PDF.
     *
     * <p>{@code GET /v1/account/invoices/{id}/pdf}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountInvoicesIdPdf(String id) {
        return call("GET", "/v1/account/invoices/{id}/pdf", new String[] {id}, null, null);
    }

    /**
     * List WhatsApp contacts.
     *
     * <p>{@code GET /v1/spaces/{key}/whatsapp/contacts}, scope {@code contacts:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyWhatsappContacts(String key) {
        return call("GET", "/v1/spaces/{key}/whatsapp/contacts", new String[] {key}, null, null);
    }

    /**
     * Add a WhatsApp contact.
     *
     * <p>{@code POST /v1/spaces/{key}/whatsapp/contacts}, scope {@code contacts:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyWhatsappContacts(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/whatsapp/contacts", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Make a new join code for a contact.
     *
     * <p>{@code POST /v1/spaces/{key}/whatsapp/contacts/{contact}/code}, scope {@code contacts:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyWhatsappContactsContactCode(String key, String contact, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/whatsapp/contacts/{contact}/code", new String[] {key, contact}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Rename a WhatsApp contact, or change its language.
     *
     * <p>{@code PATCH /v1/spaces/{key}/whatsapp/contacts/{contact}}, scope {@code contacts:write}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1SpacesKeyWhatsappContactsContact(String key, String contact, Object body) {
        return call("PATCH", "/v1/spaces/{key}/whatsapp/contacts/{contact}", new String[] {key, contact}, null, body);
    }

    /**
     * Remove a WhatsApp contact.
     *
     * <p>{@code DELETE /v1/spaces/{key}/whatsapp/contacts/{contact}}, scope {@code contacts:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyWhatsappContactsContact(String key, String contact, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/whatsapp/contacts/{contact}", new String[] {key, contact}, query, null);
    }

    /**
     * The WhatsApp numbers alerts can come from.
     *
     * <p>{@code GET /v1/spaces/{key}/whatsapp/numbers}, scope {@code contacts:read}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyWhatsappNumbers(String key) {
        return call("GET", "/v1/spaces/{key}/whatsapp/numbers", new String[] {key}, null, null);
    }

    /**
     * Connect the Space's own WhatsApp number.
     *
     * <p>{@code POST /v1/spaces/{key}/whatsapp/numbers}, scope {@code secrets:write}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyWhatsappNumbers(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/whatsapp/numbers", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Disconnect one of the Space's own WhatsApp numbers.
     *
     * <p>{@code DELETE /v1/spaces/{key}/whatsapp/numbers/{number}}, scope {@code secrets:write}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1SpacesKeyWhatsappNumbersNumber(String key, String number, Map<String, ?> query) {
        return call("DELETE", "/v1/spaces/{key}/whatsapp/numbers/{number}", new String[] {key, number}, query, null);
    }

    /**
     * Your brand.
     *
     * <p>{@code GET /v1/account/brand}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountBrand() {
        return call("GET", "/v1/account/brand", new String[] {}, null, null);
    }

    /**
     * Keep your brand.
     *
     * <p>{@code PUT /v1/account/brand}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1AccountBrand(Object body) {
        return call("PUT", "/v1/account/brand", new String[] {}, null, body);
    }

    /**
     * Remove your brand.
     *
     * <p>{@code DELETE /v1/account/brand}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1AccountBrand() {
        return call("DELETE", "/v1/account/brand", new String[] {}, null, null);
    }

    /**
     * A brand's logo or icon.
     *
     * <p>{@code GET /v1/brands/{id}/{what}}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1BrandsIdWhat(String id, String what) {
        return call("GET", "/v1/brands/{id}/{what}", new String[] {id, what}, null, null);
    }

    /**
     * Your company's sign-in.
     *
     * <p>{@code GET /v1/account/sso}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountSso() {
        return call("GET", "/v1/account/sso", new String[] {}, null, null);
    }

    /**
     * Connect an identity provider.
     *
     * <p>{@code POST /v1/account/sso/connections}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountSsoConnections(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/sso/connections", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Change a connection.
     *
     * <p>{@code PATCH /v1/account/sso/connections/{id}}
     * @param body a Map or List, sent as JSON
     * @param ifMatch the header {@code If-Match}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1AccountSsoConnectionsId(String id, Object body, String ifMatch) {
        return call("PATCH", "/v1/account/sso/connections/{id}", new String[] {id}, null, body, "If-Match", ifMatch);
    }

    /**
     * Remove a connection.
     *
     * <p>{@code DELETE /v1/account/sso/connections/{id}}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1AccountSsoConnectionsId(String id, Map<String, ?> query) {
        return call("DELETE", "/v1/account/sso/connections/{id}", new String[] {id}, query, null);
    }

    /**
     * Your classes.
     *
     * <p>{@code GET /v1/account/classes}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountClasses() {
        return call("GET", "/v1/account/classes", new String[] {}, null, null);
    }

    /**
     * Make a class.
     *
     * <p>{@code POST /v1/account/classes}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountClasses(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/classes", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * A class and every student's work.
     *
     * <p>{@code GET /v1/account/classes/{class}}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1AccountClassesClass(String class_) {
        return call("GET", "/v1/account/classes/{class}", new String[] {class_}, null, null);
    }

    /**
     * Change a class: its name, the lock, sharing.
     *
     * <p>{@code PATCH /v1/account/classes/{class}}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1AccountClassesClass(String class_, Object body) {
        return call("PATCH", "/v1/account/classes/{class}", new String[] {class_}, null, body);
    }

    /**
     * Make a new code for a class.
     *
     * <p>{@code POST /v1/account/classes/{class}/code}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountClassesClassCode(String class_, Object body, String idempotencyKey) {
        return call("POST", "/v1/account/classes/{class}/code", new String[] {class_}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * End a class.
     *
     * <p>{@code POST /v1/account/classes/{class}/end}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountClassesClassEnd(String class_, Object body, String idempotencyKey) {
        return call("POST", "/v1/account/classes/{class}/end", new String[] {class_}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Let a student back in on another computer or phone.
     *
     * <p>{@code POST /v1/account/classes/{class}/people/{student}/back}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountClassesClassPeopleStudentBack(String class_, String student, Object body, String idempotencyKey) {
        return call("POST", "/v1/account/classes/{class}/people/{student}/back", new String[] {class_, student}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Send to all: the class's own Space into every student's.
     *
     * <p>{@code POST /v1/account/classes/{class}/send}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountClassesClassSend(String class_, Object body, String idempotencyKey) {
        return call("POST", "/v1/account/classes/{class}/send", new String[] {class_}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * What class a code is for.
     *
     * <p>{@code POST /v1/classes/look}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1ClassesLook(Object body, String idempotencyKey) {
        return call("POST", "/v1/classes/look", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Join a class with its code.
     *
     * <p>{@code POST /v1/classes/join}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1ClassesJoin(Object body, String idempotencyKey) {
        return call("POST", "/v1/classes/join", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Come back to a class on another computer or phone.
     *
     * <p>{@code POST /v1/classes/back}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1ClassesBack(Object body, String idempotencyKey) {
        return call("POST", "/v1/classes/back", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Take your Space of an ended class with you.
     *
     * <p>{@code POST /v1/classes/keep}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1ClassesKeep(Object body, String idempotencyKey) {
        return call("POST", "/v1/classes/keep", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Give an account the Classroom plan until a day.
     *
     * <p>{@code POST /v1/staff/accounts/{account}/classroom}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1StaffAccountsAccountClassroom(String account, Object body, String idempotencyKey) {
        return call("POST", "/v1/staff/accounts/{account}/classroom", new String[] {account}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Make a SCIM token.
     *
     * <p>{@code POST /v1/account/sso/connections/{id}/scim-token}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountSsoConnectionsIdScimtoken(String id, Object body, String idempotencyKey) {
        return call("POST", "/v1/account/sso/connections/{id}/scim-token", new String[] {id}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Stop the SCIM token.
     *
     * <p>{@code DELETE /v1/account/sso/connections/{id}/scim-token}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1AccountSsoConnectionsIdScimtoken(String id, Map<String, ?> query) {
        return call("DELETE", "/v1/account/sso/connections/{id}/scim-token", new String[] {id}, query, null);
    }

    /**
     * Add an email domain.
     *
     * <p>{@code POST /v1/account/sso/domains}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountSsoDomains(Object body, String idempotencyKey) {
        return call("POST", "/v1/account/sso/domains", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Check a domain's DNS record now.
     *
     * <p>{@code POST /v1/account/sso/domains/{domain}/check}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1AccountSsoDomainsDomainCheck(String domain, Object body, String idempotencyKey) {
        return call("POST", "/v1/account/sso/domains/{domain}/check", new String[] {domain}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * Make the company's sign-in the only way in for a domain, or not.
     *
     * <p>{@code PATCH /v1/account/sso/domains/{domain}}
     * @param body a Map or List, sent as JSON
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1AccountSsoDomainsDomain(String domain, Object body) {
        return call("PATCH", "/v1/account/sso/domains/{domain}", new String[] {domain}, null, body);
    }

    /**
     * Remove a domain.
     *
     * <p>{@code DELETE /v1/account/sso/domains/{domain}}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1AccountSsoDomainsDomain(String domain, Map<String, ?> query) {
        return call("DELETE", "/v1/account/sso/domains/{domain}", new String[] {domain}, query, null);
    }

    /**
     * SCIM: what this server can do.
     *
     * <p>{@code GET /v1/scim/v2/ServiceProviderConfig}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1ScimV2ServiceProviderConfig() {
        return call("GET", "/v1/scim/v2/ServiceProviderConfig", new String[] {}, null, null);
    }

    /**
     * SCIM: the kinds of resource.
     *
     * <p>{@code GET /v1/scim/v2/ResourceTypes}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1ScimV2ResourceTypes() {
        return call("GET", "/v1/scim/v2/ResourceTypes", new String[] {}, null, null);
    }

    /**
     * SCIM: the schemas.
     *
     * <p>{@code GET /v1/scim/v2/Schemas}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1ScimV2Schemas() {
        return call("GET", "/v1/scim/v2/Schemas", new String[] {}, null, null);
    }

    /**
     * SCIM: list or find Users.
     *
     * <p>{@code GET /v1/scim/v2/Users}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1ScimV2Users() {
        return call("GET", "/v1/scim/v2/Users", new String[] {}, null, null);
    }

    /**
     * SCIM: add a User.
     *
     * <p>{@code POST /v1/scim/v2/Users}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1ScimV2Users(Object body, String idempotencyKey) {
        return call("POST", "/v1/scim/v2/Users", new String[] {}, null, body, "Idempotency-Key", idempotencyKey);
    }

    /**
     * SCIM: read a User.
     *
     * <p>{@code GET /v1/scim/v2/Users/{id}}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1ScimV2UsersId(String id) {
        return call("GET", "/v1/scim/v2/Users/{id}", new String[] {id}, null, null);
    }

    /**
     * SCIM: replace a User.
     *
     * <p>{@code PUT /v1/scim/v2/Users/{id}}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object putV1ScimV2UsersId(String id, Object body) {
        return call("PUT", "/v1/scim/v2/Users/{id}", new String[] {id}, null, body);
    }

    /**
     * SCIM: change a User.
     *
     * <p>{@code PATCH /v1/scim/v2/Users/{id}}
     * @param body a Map or List, sent as JSON; a String is sent as text, as it is
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object patchV1ScimV2UsersId(String id, Object body) {
        return call("PATCH", "/v1/scim/v2/Users/{id}", new String[] {id}, null, body);
    }

    /**
     * SCIM: remove a User.
     *
     * <p>{@code DELETE /v1/scim/v2/Users/{id}}
     * @param query may be null; by name: {@code dry_run}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object deleteV1ScimV2UsersId(String id, Map<String, ?> query) {
        return call("DELETE", "/v1/scim/v2/Users/{id}", new String[] {id}, query, null);
    }

    /**
     * The audit log.
     *
     * <p>{@code GET /v1/spaces/{key}/audit}, scope {@code audit:read}
     * @param query may be null; by name: {@code limit}, {@code cursor}, {@code from}, {@code to}, {@code caller}
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object getV1SpacesKeyAudit(String key, Map<String, ?> query) {
        return call("GET", "/v1/spaces/{key}/audit", new String[] {key}, query, null);
    }

    /**
     * Export the audit log as a file.
     *
     * <p>{@code POST /v1/spaces/{key}/audit/exports}, scope {@code audit:read}
     * @param body a Map or List, sent as JSON
     * @param idempotencyKey the header {@code Idempotency-Key}; may be null
     * @return the answer as JSON: a Map, a List, or null when there is none
     * @throws ProblemException what the API answered when it did not do it; a {@link LimitException} at a limit of the plan
     */
    public Object postV1SpacesKeyAuditExports(String key, Object body, String idempotencyKey) {
        return call("POST", "/v1/spaces/{key}/audit/exports", new String[] {key}, null, body, "Idempotency-Key", idempotencyKey);
    }
}
