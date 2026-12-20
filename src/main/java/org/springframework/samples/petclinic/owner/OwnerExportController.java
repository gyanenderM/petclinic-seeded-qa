package org.springframework.samples.petclinic.owner;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exports owners as JSON for the reporting team.
 */
@RestController
class OwnerExportController {

	private final OwnerSearchDao search;

	OwnerExportController(OwnerSearchDao search) {
		this.search = search;
	}

	@GetMapping("/api/owners/export")
	List<Map<String, String>> export(@RequestParam String city) {
		return this.search.findByCity(city)
			.stream()
			.map(o -> Map.of("name", o.getFirstName() + " " + o.getLastName(), "address", o.getAddress(),
					"telephone", o.getTelephone()))
			.toList();
	}

}
