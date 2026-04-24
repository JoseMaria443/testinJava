describe('SauceDemo - agregar 4 articulos al carrito', () => {
  const productsToAdd = [
    'Sauce Labs Backpack',
    'Sauce Labs Bike Light',
    'Sauce Labs Bolt T-Shirt',
    'Sauce Labs Fleece Jacket',
  ];

  const toButtonId = (productName) => `add-to-cart-${productName.toLowerCase().replace(/ /g, '-')}`;

  it('agrega 4 productos y muestra resultados en consola', () => {
    cy.visit('/');

    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();

    cy.get('#inventory_container').should('be.visible');
    cy.task('log', 'Login correcto');

    productsToAdd.forEach((productName) => {
      cy.contains('.inventory_item_name', productName)
        .parents('.inventory_item')
        .within(() => {
          cy.get('.inventory_item_price')
            .invoke('text')
            .then((price) => {
              cy.task('log', `Producto: ${productName} | Precio: ${price.trim()}`);
            });
        });

      cy.get(`#${toButtonId(productName)}`).click();

      cy.get('.shopping_cart_badge').should('have.text', String(productsToAdd.indexOf(productName) + 1));
    });

    cy.get('.shopping_cart_badge')
      .should('have.text', '4')
      .then((badge) => {
        cy.task('log', `Articulos en el carrito: ${badge.text().trim()}`);
        cy.task('log', 'Prueba Cypress completada con exito');
      });
  });
});
