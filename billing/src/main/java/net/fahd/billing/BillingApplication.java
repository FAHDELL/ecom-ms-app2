package net.fahd.billing;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.vault.core.VaultTemplate;
import org.springframework.vault.support.Versioned;

import java.util.Map;

@SpringBootApplication
public class BillingApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillingApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(VaultTemplate vaultTemplate) {
		return args -> {
			Versioned.Metadata metadata = vaultTemplate.opsForVersionedKeyValue("secret")
					.put("Keypair", Map.of("priKey", "1234", "pubKey", "5678"));
			System.out.println(metadata);
		};
	}

}
